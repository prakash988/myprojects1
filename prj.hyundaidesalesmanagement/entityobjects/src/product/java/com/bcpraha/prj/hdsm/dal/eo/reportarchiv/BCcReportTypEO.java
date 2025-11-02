package com.bcpraha.prj.hdsm.dal.eo.reportarchiv;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.Immutable;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.bl.common.system.BCnReportTyp;
import com.bcpraha.prj.hdsm.dal.common.reportarchiv.BCcReportTypEnumType;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcReportTypEO}
 * </p>
 * <p>
 * Description: Report typ EO which is mapping REPORT_TYP db table
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 7/23/2019 9:28 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.REPORT_TYP_ENTITY.ENTITY_NAME)
public class BCcReportTypEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.REPORT_TYP_ENTITY.ID_REPORT_TYP__NAME, unique = true)
	private Long idReportTyp;

	@Nullable(BCcgDbMetadata.REPORT_TYP_ENTITY.BEZEICHNUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.REPORT_TYP_ENTITY.BEZEICHNUNG__LENGTH)
	@Column(name = BCcgDbMetadata.REPORT_TYP_ENTITY.BEZEICHNUNG__NAME)
	private String bezeichnung;

	@Type(type = BCcReportTypEnumType.PATH)
	@Nullable(value = BCcgDbMetadata.REPORT_TYP_ENTITY.PROGRAM_CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.REPORT_TYP_ENTITY.PROGRAM_CODE__NAME)
	private BCnReportTyp reportTyp;

	@Override
	protected Object getBusinessKey() {
		return idReportTyp;
	}

	/**
	 * @return the idReportTyp
	 */
	public Long getIdReportTyp() {
		return idReportTyp;
	}

	/**
	 * @return the bezeichnung
	 */
	public String getBezeichnung() {
		return bezeichnung;
	}

	/**
	 * @return the reportTyp
	 */
	public BCnReportTyp getReportTyp() {
		return reportTyp;
	}

}
