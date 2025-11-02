package com.bcpraha.prj.hdsm.dal.eo.anfrage;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;

import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.haendler.BCcHaendlerEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcKulanzBezugPramienantragEO}
 * </p>
 * <p>
 * Description:BCcKulanzBezugPramienantragEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2023 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Prakash Gangappa
 * @date 03-10-2023 13:36
 */
@Entity
@Table(name = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.ENTITY_NAME)
public class BCcKulanzBezugPramienantragEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.ID_KULANZ_BEZUG_PRAEMIENANTRAG__NAME, unique = true)
	private Long idKulanzBezugPramienantrag;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.ID_KULANZ__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.ID_KULANZ__NULLABLE)
	private BCcKulanzEO kulanz;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.ID_HAENDLER__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.ID_HAENDLER__NULLABLE)
	private BCcHaendlerEO handler;

	@Column(name = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.FGN__NAME)
	@Nullable(value = BCcgDbMetadata.KULANZ_BEZUG_PRAEMIENANTRAG_ENTITY.FGN__NULLABLE)
	private String fgn;



	/**
	 * @return the idKulanzBezugPramienantrag
	 */
	public Long getIdKulanzBezugPramienantrag() {
		return idKulanzBezugPramienantrag;
	}

	@Override
	protected Object getBusinessKey() {
		return this.getIdKulanzBezugPramienantrag();
	}

	/**
	 * @return the kulanz
	 */
	public BCcKulanzEO getKulanz() {
		return kulanz;
	}

	/**
	 * @param aKulanz the kulanz
	 */
	public void setKulanz(BCcKulanzEO aKulanz) {
		kulanz = aKulanz;
	}

	/**
	 * @return the handler
	 */
	public BCcHaendlerEO getHandler() {
		return handler;
	}

	/**
	 * @param aHandler the handler
	 */
	public void setHandler(BCcHaendlerEO aHandler) {
		handler = aHandler;
	}

	/**
	 * @return the fgn
	 */
	public String getFgn() {
		return fgn;
	}

	/**
	 * @param aFgn the fgn
	 */
	public void setFgn(String aFgn) {
		fgn = aFgn;
	}

}
