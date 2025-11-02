package com.bcpraha.prj.psafs.dal.eo.task;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCcMandantEO;
import com.bcpraha.prj.psafs.dal.eo.system.BCiMandantDependentEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>Title: {@link BCcTaskCategoryEO}</p>
 * <p>Description: Task category EO</p>
 * <p>Copyright: Copyright (c) 2013 Baader Computer</p>
 * <p>Company: Baader Computer</p>
 *
 * @author Roman Kunovsky
 * @date 3.2.2013 19:17:58
 * @version $Rev$
 *
 */

@Entity
@Table(name = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcTaskCategoryEO extends BCcCommonPersistentEO implements BCiMandantDependentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type=BCcCommonDataIdUserType.PATH, parameters=@Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId taskCategoryId;

	@Column(name = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.TASK_CATEGORY_NAME_LENGTH)
	private String taskCategoryName;
	
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.MANDANT_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.MANDANT_ID_FIELD_NAME, nullable = BCcgMetadata.LTA_TASK_CATEGORY_ENTITY.MANDANT_ID_NULLABLE)
	private BCcMandantEO mandant;
	
	
	/**
	 * Constructs {@link BCcTaskCategoryEO}
	 */
	public BCcTaskCategoryEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getTaskCategoryId();
	}
	
	/**
	 * @return the taskCategoryId
	 */
	public BCcDataId getTaskCategoryId() {
		return taskCategoryId;
	}
	
	
	/**
	 * @return the taskCategoryName
	 */
	public String getTaskCategoryName() {
		return taskCategoryName;
	}
	
	/**
	 * @param aTaskCategoryName the taskCategoryName to set
	 */
	public void setTaskCategoryName(String aTaskCategoryName) {
		taskCategoryName = aTaskCategoryName;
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
	
}
