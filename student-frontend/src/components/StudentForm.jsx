import { useState } from "react";

const emptyForm = { name: "", available_days : "", speciality: "",phone_number:"" };

function StudentForm({ initial, onSave, onCancel }) {
  const [form, setForm] = useState(
    initial
      ? { name: initial.name, available_days: initial.available_days, speciality: initial.speciality,phone_number:initial.phone_number }
      : emptyForm
  );

  const handleChange = (e) =>
    setForm({ ...form, [e.target.name]: e.target.value });

  const handleSubmit = async (e) => {
    e.preventDefault();
    const ok = await onSave(form);
    if (ok && !initial) setForm(emptyForm); // clear after adding
  };

  return (
    <form className="card student-form" onSubmit={handleSubmit}>
      <h3>{initial ? `Edit student #${initial.id}` : "Add student"}</h3>
      <input name="name" placeholder="Name" value={form.name} onChange={handleChange} required />
      <input name="available_days" type="text" placeholder="Available Days" value={form.available_days} onChange={handleChange} required />
      <input name="speciality" placeholder="Speciality" value={form.speciality} onChange={handleChange} required />
    <input name="phone_number" type="tel" placeholder="Phone Number" value={form.phone_number} onChange={handleChange} required />

      <div className="row">
        <button type="submit">{initial ? "Update" : "Add"}</button>
        {initial && (
          <button type="button" className="secondary" onClick={onCancel}>Cancel</button>
        )}
      </div>
    </form>
  );
}

export default StudentForm