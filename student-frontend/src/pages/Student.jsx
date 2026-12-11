import { useEffect, useState } from "react";
import api from "../api/axios";
import { useAuth } from "../context/AuthContext";
import StudentForm from "../components/StudentForm";

function Students() {
  const { isDoctor } = useAuth();
  const [students, setStudents] = useState([]);
  const [editing, setEditing] = useState(null);
  const [error, setError] = useState("");
  const [loading, setLoading] = useState(true);

  const loadStudents = async () => {
    try {
      const { data } = await api.get("/students");
      setStudents(data);
      setError("");
    } catch {
      setError("Could not load students");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    loadStudents();
  }, []);

  const handleSave = async (student) => {
    try {
      if (editing) {
        await api.put(`/students/${editing.id}`, student);
      } else {
        await api.post("/students", student);
      }
      setEditing(null);
      await loadStudents();
      return true;
    } catch (err) {
      setError(err.response?.status === 403 ? "Only doctors can perform modification" : "Save failed");
      return false;
    }
  };

  const handleDelete = async (id) => {
    if (!window.confirm("Delete this student?")) return;
    try {
      await api.delete(`/students/${id}`);
      await loadStudents();
    } catch (err) {
      setError(err.response?.status === 403 ? "Only doctors can perform modification" : "Delete failed");
    }
  };

  return (
    <div>
      <h2>Doctor Directory</h2>
      {error && <p className="error">{error}</p>}

      {isDoctor && (
        <StudentForm
          key={editing?.id ?? "new"}
          initial={editing}
          onSave={handleSave}
          onCancel={() => setEditing(null)}
        />
      )}

      {loading ? (
        <p>Loading...</p>
      ) : students.length === 0 ? (
        <p>No students yet.</p>
      ) : (
        <table>
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Speciality</th>
              <th>Contact Number</th>
              <th>Available Days</th>
              {isDoctor && <th>Actions</th>}
            </tr>
          </thead>
          <tbody>
            {students.map((s) => (
              <tr key={s.id}>
                <td>{s.id}</td>
                <td>{s.name}</td>
                <td>{s.speciality}</td>
                <td>{s.phone_number}</td>
                <td>{s.available_days}</td>
                {isDoctor && (
                  <td className="row">
                    <button className="secondary" onClick={() => setEditing(s)}>Edit</button>
                    <button className="danger" onClick={() => handleDelete(s.id)}>Delete</button>
                  </td>
                )}
              </tr>
            ))}
          </tbody>
        </table>
      )}
    </div>
  );
}

export default Students