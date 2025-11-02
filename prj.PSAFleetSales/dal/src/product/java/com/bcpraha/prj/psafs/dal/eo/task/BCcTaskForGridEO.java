package com.bcpraha.prj.psafs.dal.eo.task;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskState;
import com.bcpraha.prj.psafs.bl.common.task.BCnTaskTrafficLight;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.common.task.BCcTaskStateEnumUserType;
import com.bcpraha.prj.psafs.dal.common.task.BCcTaskTrafficLightEnumUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcTaskForGridEO}
 * </p>
 * <p>
 * Description: Task for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 3.2.2013 20:08:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcTaskForGridEO extends BCcCommonEO implements BCiMandantDependentEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DTA_TASK_ENTITY.TASK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.TASK_ID_FIELD_NAME, unique = true)
	private BCcDataId taskId;

	@ManyToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.MANDANT_ID_FIELD_NAME, nullable = false, insertable = false, updatable = false)
	private BCcMandantEO mandant;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DEALER_ENTITY.DEALER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.DEALER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId dealerId;

	@Type(type = BCcTaskTrafficLightEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.TRAFFIC_LIGHT_FIELD_NAME, insertable = false, updatable = false)
	private BCnTaskTrafficLight trafficLight;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_USER_ENTITY.USER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId responsibleUserId;
	
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.RESPONSIBLE_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String responsibleUserName;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.TASK_CATEGORY_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String taskCategoryName;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.DESCRIPTION_FIELD_NAME, insertable = false, updatable = false)
	private String description;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.TASK_CREATED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date taskCreatedAt;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.TASK_CREATED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String taskCreatedByUserName;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.DEADLINE_FIELD_NAME, insertable = false, updatable = false)
	private Date deadline;

	@Type(type = BCcTaskStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnTaskState state;

	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.STATE_CHANGED_AT_FIELD_NAME, insertable = false, updatable = false)
	private Date stateChangedAt;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.STATE_CHANGED_BY_USER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String stateChangedByUserName;

	@Column(name = BCcgMetadata.V_TASK_FOR_GRID_ENTITY.COMMENT_FIELD_NAME, insertable = false, updatable = false)
	private String comment;

	/**
	 * Constructs {@link BCcTaskForGridEO}
	 */
	public BCcTaskForGridEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTaskId();
	}

	/**
	 * @return the taskId
	 */
	public BCcDataId getTaskId() {
		return taskId;
	}

	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}

	@Override
	public BCcDataId getMandantId() {
		if (mandant == null) {
			return null;
		}
		else {
			return mandant.getMandantId();
		}
	}	
	
	/**
	 * @return identifier of the dealer
	 */
	public BCcDataId getDealerId() {
		return dealerId;
	}

	/**
	 * @return the trafficLight
	 */
	public BCnTaskTrafficLight getTrafficLight() {
		return trafficLight;
	}
	
	/**
	 * @return the responsibleUserId
	 */
	public BCcDataId getResponsibleUserId() {
		return responsibleUserId;
	}

	/**
	 * @return the responsibleUserName
	 */
	public String getResponsibleUserName() {
		return responsibleUserName;
	}

	/**
	 * @return the taskCategoryName
	 */
	public String getTaskCategoryName() {
		return taskCategoryName;
	}
	
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @return the taskCreatedAt
	 */
	public Date getTaskCreatedAt() {
		return taskCreatedAt;
	}

	/**
	 * @return the taskCreatedByUserName
	 */
	public String getTaskCreatedByUserName() {
		return taskCreatedByUserName;
	}

	/**
	 * @return the deadline
	 */
	public Date getDeadline() {
		return deadline;
	}

	/**
	 * @return the state
	 */
	public BCnTaskState getState() {
		return state;
	}

	/**
	 * @return the stateChangedAt
	 */
	public Date getStateChangedAt() {
		return stateChangedAt;
	}

	/**
	 * @return the stateChangedByUserName
	 */
	public String getStateChangedByUserName() {
		return stateChangedByUserName;
	}

	/**
	 * @return the comment
	 */
	public String getComment() {
		return comment;
	}

}
