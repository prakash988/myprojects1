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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.hibernate.type.BCcDateTimeUserType;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.dealer.BCcDealerEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcUserEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTaskEO}</p>
 * <p>Description: Task EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 20:08:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.DTA_TASK_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DTA_TASK_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.DTA_TASK_ENTITY.SEQUENCE_NAME)
})
public class BCcTaskEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.DTA_TASK_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DTA_TASK_ENTITY.TASK_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DTA_TASK_ENTITY.TASK_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.TASK_ID_NULLABLE, unique = true)
	private BCcDataId taskId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_ENTITY.LAST_TASK_HISTORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_ENTITY.LAST_TASK_HISTORY_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.LAST_TASK_HISTORY_ID_NULLABLE)
	private BCcTaskHistoryEO lastTaskHistory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_ENTITY.DEALER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_ENTITY.DEALER_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.DEALER_ID_NULLABLE)
	private BCcDealerEO dealer;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_ENTITY.TASK_CATEGORY_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_ENTITY.TASK_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.TASK_CATEGORY_ID_NULLABLE)
	private BCcTaskCategoryEO taskCategory;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DTA_TASK_ENTITY.TASK_CREATED_BY_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DTA_TASK_ENTITY.TASK_CREATED_BY_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.TASK_CREATED_BY_NULLABLE)
	private BCcUserEO taskCreatedBy;
	
	@Type(type = BCcDateTimeUserType.PATH)
	@Column(name = BCcgMetadata.DTA_TASK_ENTITY.TASK_CREATED_AT_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.TASK_CREATED_AT_NULLABLE)
	private Date taskCreatedAt;
	
	@Column(name = BCcgMetadata.DTA_TASK_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DTA_TASK_ENTITY.DESCRIPTION_NULLABLE)
	private String description;
	
	@OrderBy(value=BCcgEntityMetadata.TASK_HISTORY_EO.TASK_HISTORY_ID + " DESC")
	@OneToMany(mappedBy = BCcgEntityMetadata.TASK_HISTORY_EO.TASK, fetch = FetchType.LAZY, cascade=CascadeType.ALL)
	private final Collection<BCcTaskHistoryEO> taskHistoryCollection = new ArrayList<>();
	
	
	/**
	 * Constructs {@link BCcTaskEO}
	 */
	public BCcTaskEO() {
		super();
	}

	/**
	 * {@inheritDoc}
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

	
	/**
	 * @return the lastTaskHistory
	 */
	public BCcTaskHistoryEO getLastTaskHistory() {
		return lastTaskHistory;
	}
	
	/**
	 * @param aLastTaskHistory the lastTaskHistory to set
	 */
	public void setLastTaskHistory(BCcTaskHistoryEO aLastTaskHistory) {
		lastTaskHistory = aLastTaskHistory;
	}

	
	@Override
	public BCcMandantEO getMandant() {
		return mandant;
	}
	
	/**
	 * @param aMandant the mandant to set
	 */
	public void setMandant(BCcMandantEO aMandant) {
		mandant = aMandant;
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
	 * @return the dealer
	 */
	public BCcDealerEO getDealer() {
		return dealer;
	}
	
	/**
	 * @param aDealer the dealer to set
	 */
	public void setDealer(BCcDealerEO aDealer) {
		dealer = aDealer;
	}
	
	
	/**
	 * @return the taskCategory
	 */
	public BCcTaskCategoryEO getTaskCategory() {
		return taskCategory;
	}
	
	/**
	 * @param aTaskCategory the taskCategory to set
	 */
	public void setTaskCategory(BCcTaskCategoryEO aTaskCategory) {
		taskCategory = aTaskCategory;
	}

	
	/**
	 * @return the taskCreatedBy
	 */
	public BCcUserEO getTaskCreatedBy() {
		return taskCreatedBy;
	}
	
	/**
	 * @param aTaskCreatedBy the taskCreatedBy to set
	 */
	public void setTaskCreatedBy(BCcUserEO aTaskCreatedBy) {
		taskCreatedBy = aTaskCreatedBy;
	}

	/**
	 * @return the identifier of the user who created the task
	 */
	public BCcDataId getTaskCreatedByUserId() {
		if (taskCreatedBy == null) {
			return null;
		}
		else {
			return taskCreatedBy.getUserId();
		}
	}
	
	
	/**
	 * @return the taskCreatedAt
	 */
	public Date getTaskCreatedAt() {
		return taskCreatedAt;
	}
	
	/**
	 * @param aTaskCreatedAt the taskCreatedAt to set
	 */
	public void setTaskCreatedAt(Date aTaskCreatedAt) {
		taskCreatedAt = aTaskCreatedAt;
	}

	
	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}
	
	/**
	 * @param aDescription the description to set
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}

	
	/**
	 * @return the taskHistoryCollection
	 */
	public Collection<BCcTaskHistoryEO> getTaskHistoryCollection() {
		return taskHistoryCollection;
	}
	

}
