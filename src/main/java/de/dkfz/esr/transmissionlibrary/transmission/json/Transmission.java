
package de.dkfz.esr.transmissionlibrary.transmission.json;


import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import de.dkfz.esr.transmissionlibrary.transmission.Call;
import de.dkfz.esr.transmissionlibrary.transmission.ITransmission;
import de.dkfz.esr.json_library.GsonClass;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeDeserializer;
import de.dkfz.esr.json_library.datetransformer.LocalDateTimeSerializer;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionStatusEnum;
import de.dkfz.esr.transmissionlibrary.enums.transmission.TransmissionSubStatusEnum;
import java.time.LocalDateTime;
import javax.ws.rs.core.MediaType;

/**
 * Concrete implementation of {@link ITransmission} for JSON serialization.
 * This class represents a transmission object that can be serialized to/from JSON
 * for REST API communication.
 *
 * <p>The class extends {@link GsonClass} for JSON serialization support and implements
 * all methods from {@link ITransmission}. It includes Jackson annotations for
 * proper date/time serialization.
 *
 * @author CTO SUDO
 */
public class Transmission extends GsonClass implements ITransmission {

	protected String transmissionId;
	protected TransmissionStatusEnum status;
	protected TransmissionSubStatusEnum subStatus;
	protected String targetSystem;
	protected String dd;
	protected String project;
	@JsonSerialize(using = LocalDateTimeSerializer.class)
	@JsonDeserialize(using = LocalDateTimeDeserializer.class)
	protected LocalDateTime date;
	protected Call link;
	protected Integer priority;
	protected String clientId;
	protected String transmissionName;
	public Transmission() {

	}
	public Transmission(String transmissionId, TransmissionStatusEnum status,
			TransmissionSubStatusEnum subStatus, String targetSystem, String project, String dd,
			Integer priority, LocalDateTime date, String serverUrl, String webContextPath) {
		setTransmissionId(transmissionId, serverUrl, webContextPath);
		setStatus(status);
		setSubStatus(subStatus);
		setDate(date);
		setProject(project);
		setTargetSystem(targetSystem);
		setPriority(priority);
		setLink(serverUrl, webContextPath);
		setDd(dd);
	}

	public String getDd() {
		return dd;
	}

	public void setDd(String dd) {
		this.dd = dd;
	}

	public Call getLink() {
		return link;
	}

	public void setLink(Call link) {
		this.link = link;
	}

	@Override
	public String getTransmissionName() {
		return transmissionName;
	}

	@Override
	public void setTransmissionName(String transmissionName) {
		this.transmissionName = transmissionName;
	}

	public String getClientId() {
		return clientId;
	}

	public void setClientId(String clientId) {
		this.clientId = clientId;
	}

	public Integer getPriority() {
		return priority;
	}

	public void setPriority(Integer priority) {
		this.priority = priority;
	}

	public Call getLink(String serverUrl, String webContextPath) {
		return createLink(serverUrl, webContextPath);
	}

	public void setLink(String serverUrl, String webContextPath) {
		this.link = createLink(serverUrl, webContextPath);
	}

	private Call createLink(String serverUrl, String webContextPath) {
		if (transmissionId != null && !transmissionId.isEmpty()) {
			Call link = new Call();
			link.setType(MediaType.APPLICATION_JSON);
			link.setRel("Transmission: " + transmissionId);
			link.setMethod("POST");
			link.setHref(
					serverUrl + webContextPath
							+ "/api/transmissions");
			TransmissionRequest request = new TransmissionRequest();
			request.setTransmissionId(transmissionId);
			link.setJson(request);
			return link;
		} else {
			return null;
		}
	}

	public String getTargetSystem() {
		return targetSystem;
	}

	public void setTargetSystem(String targetSystem) {
		this.targetSystem = targetSystem;
	}

	public String getProject() {
		return project;
	}

	public void setProject(String organisation) {
		this.project = organisation;
	}

	public String getTransmissionId() {
		return transmissionId;
	}

	public void setTransmissionId(String transmissionId) {
		this.transmissionId = transmissionId;
	}

	public void setTransmissionId(String transmissionId, String serverUrl, String webContextPath) {
		this.transmissionId = transmissionId;
		setLink(serverUrl, webContextPath);
	}

	public TransmissionStatusEnum getStatus() {
		return status;
	}

	public void setStatus(TransmissionStatusEnum status) {
		this.status = status;
	}

	public TransmissionSubStatusEnum getSubStatus() {
		return subStatus;
	}

	public void setSubStatus(TransmissionSubStatusEnum subStatus) {
		this.subStatus = subStatus;
	}

	public LocalDateTime getDate() {
		return date;
	}

	public void setDate(LocalDateTime date) {
		this.date = date;
	}

}
