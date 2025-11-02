package com.bcpraha.prj.hdsm.dal.eo.haendler;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcHaendlerArtEO}
 * </p>
 * <p>
 * Description: Dealer TYPE EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 1/25/2019 6:38 AM
 */
@Entity
@Table(name = BCcgDbMetadata.HAENDLER_ART_ENTITY.ENTITY_NAME)
public class BCcHaendlerArtEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.HAENDLER_ART_ENTITY.ID_HAENDLER_ART__NAME, unique = true)
	private Long idHaendlerArt;

	@Nullable(BCcgDbMetadata.HAENDLER_ART_ENTITY.CODE__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_ART_ENTITY.CODE__NAME)
	private Integer code;

	@Nullable(BCcgDbMetadata.HAENDLER_ART_ENTITY.BEZEICHNUNG__NULLABLE)
	@Size(max = BCcgDbMetadata.HAENDLER_ART_ENTITY.BEZEICHNUNG__LENGTH)
	@Column(name = BCcgDbMetadata.HAENDLER_ART_ENTITY.BEZEICHNUNG__NAME)
	private String bezeichnung;

	@Nullable(BCcgDbMetadata.HAENDLER_ART_ENTITY.IST_NEUWAGEN__NULLABLE)
	@Column(name = BCcgDbMetadata.HAENDLER_ART_ENTITY.IST_NEUWAGEN__NAME)
	private Boolean istNeuwagen;

	@Override
	protected Object getBusinessKey() {
		return null;
	}

	/**
	 * @return the idHaendlerArt
	 */
	public Long getIdHaendlerArt() {
		return idHaendlerArt;
	}

	/**
	 * @param aIdHaendlerArt the idHaendlerArt
	 */
	public void setIdHaendlerArt(Long aIdHaendlerArt) {
		idHaendlerArt = aIdHaendlerArt;
	}

	/**
	 * @return the bezeichnung
	 */
	public String getBezeichnung() {
		return bezeichnung;
	}

	/**
	 * @param aBezeichnung the bezeichnung
	 */
	public void setBezeichnung(String aBezeichnung) {
		bezeichnung = aBezeichnung;
	}

	/**
	 * @return the code
	 */
	public Integer getCode() {
		return code;
	}

	/**
	 * @param aCode the code
	 */
	public void setCode(Integer aCode) {
		code = aCode;
	}

	/**
	 * @return the istNeuwagen
	 */
	public Boolean getIstNeuwagen() {
		return istNeuwagen;
	}

	/**
	 * @param aIstNeuwagen the istNeuwagen
	 */
	public void setIstNeuwagen(Boolean aIstNeuwagen) {
		istNeuwagen = aIstNeuwagen;
	}
}
