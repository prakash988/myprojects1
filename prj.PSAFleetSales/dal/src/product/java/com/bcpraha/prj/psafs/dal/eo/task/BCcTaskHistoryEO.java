package com.bcpraha.prj.psafs.dal.eo.task;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Formula;
import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.task.BCcTaskStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.task.BCcTaskTrafficLightEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTaskHistoryEO}</p>
 * <p>Description: Task history EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:16:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.SEQUENCE_NAME)
})
public class BCcTaskHistoryEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.TASK_HISTORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.TASK_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.TASK_HISTORY_ID_NULLABLE, unique = true)
	private BCcDataId taskHistoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.TASK_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.TASK_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.TASK_ID_NULLABLE)
	private BCcTaskEO task;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.DEADLINE_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.DEADLINE_NULLABLE)
	private Date deadline;

	@Type(type=BCcTaskStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_NULLABLE, length = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_LENGTH)
	private BCnTaskState state;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_BY_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_BY_NULLABLE)
	private BCcUserEO stateChangedBy;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_AT_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_CHANGED_AT_NULLABLE)
	private Date stateChangedAt;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	private BCcUserEO responsibleUser;

	@Column(name = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.COMMENT_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_HISTORY_ENTITY.COMMENT_NULLABLE)
	private String comment;
	
	/*
	 * There is the type Object because of error in the
	 * org.hibernate.cfg.annotations.SimpleValueBinder.setType(XProperty, XClass).
	 * 
	 * https://hibernate.onjira.com/browse/HHH-6347
	 */
	@Type(type = BCcTaskTrafficLightEnumUserType.PATH)
	@Formula("(select dbo.resolveTaskTrafficLight(" + BCcgMetadata.DTA_TASK_HISTORY_ENTITY.STATE_FIELD_NAME + ", "
			+ BCcgMetadata.DTA_TASK_HISTORY_ENTITY.DEADLINE_FIELD_NAME + "))")
	private Object taskTrafficLight; 
	
	@OneToMany(mappedBy = BCcgEntityMetadata.TASK_DOCUMENT_HISTORY_EO.TASK_HISTORY, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	private final Collection<BCcTaskDocumentHistoryEO> taskDocumentHistoryCollection = new ArrayList<>();
	
	
	/**
	 * Constructs {@link BCcTaskHistoryEO}
	 */
	public BCcTaskHistoryEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTaskHistoryId();
	}


	/**
	 * @return the taskHistoryId
	 */
	public BCcDataId getTaskHistoryId() {
		return taskHistoryId;
	}

	
	/**
	 * @return the task
	 */
	public BCcTaskEO getTask() {
		return task;
	}
	
	/**
	 * @param aTask the task to set
	 */
	public void setTask(BCcTaskEO aTask) {
		task = aTask;
	}

	
	/**
	 * @return the deadline
	 */
	public Date getDeadline() {
		return deadline;
	}
	
	/**
	 * @param aDeadline the deadline to set
	 */
	public void setDeadline(Date aDeadline) {
		deadline = aDeadline;
	}

	
	/**
	 * @return the state
	 */
	public BCnTaskState getState() {
		return state;
	}
	
	/**
	 * @param aState the state to set
	 */
	public void setState(BCnTaskState aState) {
		state = aState;
	}

	
	/**
	 * @return the stateChangedBy
	 */
	public BCcUserEO getStateChangedBy() {
		return stateChangedBy;
	}
	
	/**
	 * @param aStateChangedBy the stateChangedBy to set
	 */
	public void setStateChangedBy(BCcUserEO aStateChangedBy) {
		stateChangedBy = aStateChangedBy;
	}

	
	/**
	 * @return the stateChangedAt
	 */
	public Date getStateChangedAt() {
		return stateChangedAt;
	}
	
	/**
	 * @param aStateChangedAt the stateChangedAt to set
	 */
	public void setStateChangedAt(Date aStateChangedAt) {
		stateChangedAt = aStateChangedAt;
	}

	
	/**
	 * @return the responsibleUser
	 */
	public BCcUserEO getResponsibleUser() {
		return responsibleUser;
	}
	
	/**
	 * @param aResponsibleUser the responsibleUser to set
	 */
	public void setResponsibleUser(BCcUserEO aResponsibleUser) {
		responsibleUser = aResponsibleUser;
	}

	
	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}
	
	/**
	 * @param aComment the comment to set
	 */
	public void setComment(String aComment) {
		comment = aComment;
	}

	
	/**
	 * @return the taskTrafficLight
	 */
	public BCnTaskTrafficLight getTaskTrafficLight() {
		return (BCnTaskTrafficLight) taskTrafficLight;
	}
	
	
	/**
	 * @return the taskDocumentHistoryCollection
	 */
	public Collection<BCcTaskDocumentHistoryEO> getTaskDocumentHistoryCollection() {
		return taskDocumentHistoryCollection;
	}
	
}
