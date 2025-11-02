package com.bcpraha.prj.psafs.dal.eo.system;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcJobEO}
 * </p>
 * <p>
 * Description: Job EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 * 
 * @author Roman Kunovsky
 * @date 1.2.2013 19:29:58
 * @version $Rev$
 */

@Entity
@Table(name = BCcgMetadata.LSY_JOB_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_JOB_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_TABLE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_COLUMN_VALUE_NAME),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE_PARAM, value = BCcCommonPersistentEO.SEQUENCE_INITIAL_VALUE),
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME_PARAM, value = BCcgMetadata.LSY_JOB_ENTITY.SEQUENCE_NAME)
})
public class BCcJobEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.TABLE, generator = BCcgMetadata.LSY_JOB_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_JOB_ENTITY.JOB_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_JOB_ENTITY.JOB_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_JOB_ENTITY.JOB_ID_NULLABLE, unique = true)
	private BCcDataId jobId;

	@Nullable(BCcgMetadata.LSY_JOB_ENTITY.JOB_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_JOB_ENTITY.JOB_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_JOB_ENTITY.JOB_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_JOB_ENTITY.JOB_CODE_NULLABLE, length = BCcgMetadata.LSY_JOB_ENTITY.JOB_CODE_LENGTH)
	private String jobCode;

	@Nullable(BCcgMetadata.LSY_JOB_ENTITY.JOB_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_JOB_ENTITY.JOB_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_JOB_ENTITY.JOB_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_JOB_ENTITY.JOB_NAME_NULLABLE, length = BCcgMetadata.LSY_JOB_ENTITY.JOB_NAME_LENGTH)
	private String jobName;

	@Nullable(BCcgMetadata.LSY_JOB_ENTITY.IS_DEALER_JOB_NULLABLE)
	@Column(name = BCcgMetadata.LSY_JOB_ENTITY.IS_DEALER_JOB_FIELD_NAME, nullable = BCcgMetadata.LSY_JOB_ENTITY.IS_DEALER_JOB_NULLABLE)
	private boolean dealerJob;
	
	/**
	 * Constructs {@link BCcJobEO}
	 */
	public BCcJobEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 * 
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getJobId();
	}

	/**
	 * @return the jobId
	 */
	public BCcDataId getJobId() {
		return jobId;
	}

	
	@Override
	public BCcDataId getItemId() {
		return getJobId();
	}

	/**
	 * @return the jobCode
	 */
	public String getJobCode() {
		return jobCode;
	}

	@Override
	public String getItemCode() {
		return getJobCode();
	}
	
	/**
	 * @param aJobCode the jobCode to set
	 */
	public void setJobCode(String aJobCode) {
		jobCode = aJobCode;
	}

	
	/**
	 * @return the jobName
	 */
	public String getJobName() {
		return jobName;
	}

	@Override
	public String getItemName() {
		return getJobName();
	}
	
	/**
	 * @param aJobName the jobName to set
	 */
	public void setJobName(String aJobName) {
		jobName = aJobName;
	}

	
	/**
	 * @return the dealerJob
	 */
	public boolean isDealerJob() {
		return dealerJob;
	}
	
	/**
	 * @param aDealerJob the dealerJob to set
	 */
	public void setDealerJob(boolean aDealerJob) {
		dealerJob = aDealerJob;
	}
	
}
