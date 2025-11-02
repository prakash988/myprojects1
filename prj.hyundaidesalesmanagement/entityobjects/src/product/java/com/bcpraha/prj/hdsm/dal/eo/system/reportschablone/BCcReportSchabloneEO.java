package com.bcpraha.prj.hdsm.dal.eo.system.reportschablone;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.prj.hdsm.bl.common.system.reportschablone.BCnReportSchabloneProgramCode;
import com.bcpraha.prj.hdsm.dal.common.system.reportschablone.BCcReportSchabloneProgramCodeEnumUserType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.document.BCcDokumentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcReportSchabloneEO}
 * </p>
 * <p>
 * Description: BCcReportSchabloneEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 5/29/2020 10:55 AM
 */
@javax.persistence.Entity
@Immutable
@Table(name = BCcgDbMetadata.REPORT_SCHABLONE_ENTITY.ENTITY_NAME)
public class BCcReportSchabloneEO extends BCcCommonPersistentEO implements Serializable, Cloneable {
	@Id
	@Column(name = BCcgDbMetadata.REPORT_SCHABLONE_ENTITY.ID_REPORT_SCHABLONE__NAME)
	private Long idReportSchablone;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.REPORT_SCHABLONE_ENTITY.ID_DOKUMENT__NAME)
	private BCcDokumentEO dokument;

	@Column(name = BCcgDbMetadata.REPORT_SCHABLONE_ENTITY.PROGRAM_CODE__NAME)
	@Type(type = BCcReportSchabloneProgramCodeEnumUserType.PATH)
	private BCnReportSchabloneProgramCode programCode;

	// We do not create property for BESCHREIBUNG, because it is not used by the application.

	/**
	 * The default constructor
	 */
	public BCcReportSchabloneEO() {
	}

	/**
	 * @return the idReportSchablone
	 */
	public Long getIdReportSchablone() {
		return idReportSchablone;
	}

	/**
	 * @return the dokument
	 */
	public BCcDokumentEO getDokument() {
		return dokument;
	}

	/**
	 * @return the programCode
	 */
	public BCnReportSchabloneProgramCode getProgramCode() {
		return programCode;
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getIdReportSchablone();
	}

	/**
	 * The generated serial version UID
	 */
	private static final long serialVersionUID = 4504867534464440925L;
}
