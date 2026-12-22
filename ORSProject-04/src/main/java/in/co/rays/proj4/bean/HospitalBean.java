package in.co.rays.proj4.bean;

import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * HospitalBean is a Java Bean class that represents hospital patient details.
 * It extends BaseBean and provides properties for patient information.
 * 
 * @author Nirmal Fayake
 * 
 * @version 1.0
 */
public class HospitalBean extends BaseBean {

	/** Patient ID */
	private String patientId;

	/** Patient name */
	private String name;

	/** Patient age */
	private int age;

	/** Patient blood group */
	private String bloodGroup;

	/** Patient disease */
	private String disease;

	/**
	 * Gets the patient ID.
	 * 
	 * @return patientId
	 */
	public String getPatientId() {
		return patientId;
	}

	/**
	 * Sets the patient ID.
	 * 
	 * @param patientId the patient ID to set
	 */
	public void setPatientId(String patientId) {
		this.patientId = patientId;
	}

	/**
	 * Gets the patient name.
	 * 
	 * @return patient name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Sets the patient name.
	 * 
	 * @param name the patient name to set
	 */
	public void setName(String name) {
		this.name = name;
	}

	/**
	 * Gets the patient age.
	 * 
	 * @return patient age
	 */
	public int getAge() {
		return age;
	}

	/**
	 * Sets the patient age.
	 * 
	 * @param age the patient age to set
	 */
	public void setAge(int age) {
		this.age = age;
	}

	/**
	 * Gets the patient blood group.
	 * 
	 * @return blood group
	 */
	public String getBloodGroup() {
		return bloodGroup;
	}

	/**
	 * Sets the patient blood group.
	 * 
	 * @param bloodGroup the blood group to set
	 */
	public void setBloodGroup(String bloodGroup) {
		this.bloodGroup = bloodGroup;
	}

	/**
	 * Gets the patient disease.
	 * 
	 * @return patient disease
	 */
	public String getDisease() {
		return disease;
	}

	/**
	 * Sets the patient disease.
	 * 
	 * @param disease the disease to set
	 */
	public void setDisease(String disease) {
		this.disease = disease;
	}

	/**
	 * Populates the HospitalBean object with data from the ResultSet.
	 * 
	 * @param rs the ResultSet containing patient details
	 */
	@Override
	public void setResultSet(ResultSet rs) {
		try {
			super.setResultSet(rs);
			setPatientId(rs.getString("patient_id"));
			setName(rs.getString("name"));
			setAge(rs.getInt("age"));
			setBloodGroup(rs.getString("blood_group"));
			setDisease(rs.getString("diseases"));
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	/**
	 * Returns the value of the bean.
	 * 
	 * @return null
	 */
	@Override
	public String getValue() {
		return null;
	}

}