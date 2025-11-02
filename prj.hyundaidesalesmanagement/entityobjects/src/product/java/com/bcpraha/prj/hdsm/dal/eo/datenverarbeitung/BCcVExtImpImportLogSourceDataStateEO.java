package com.bcpraha.prj.hdsm.dal.eo.datenverarbeitung;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVExtImpImportLogSourceDataStateEO}
 * </p>
 * <p>
 * Description: BCcVExtImpImportLogEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2021 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 1/14/2021 10:40 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_EXT_IMP_IMPORT_LOG_SOURCE_DATA_STATE_ENTITY.ENTITY_NAME)
public class BCcVExtImpImportLogSourceDataStateEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_EXT_IMP_IMPORT_LOG_SOURCE_DATA_STATE_ENTITY.ID__NAME)
	private Long id;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = BCcgDbMetadata.V_EXT_IMP_IMPORT_LOG_SOURCE_DATA_STATE_ENTITY.MAX_IMP_END__NAME)
	private Date maxImpEnd;


	/**
	 * Constructor
	 */
	public BCcVExtImpImportLogSourceDataStateEO() {
		super();
	}


	@Override
	protected Object getBusinessKey() {
		return id;
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}

	/**
	 * @return the maxImpEnd
	 */
	public Date getMaxImpEnd() {
		return maxImpEnd;
	}
}
