package com.bcpraha.prj.hdsm.dal.eo.retailforecast;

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
import com.bcpraha.prj.hdsm.dal.eo.planer.modellset.BCcModellSetEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVertriebKanalModellSetEO}
 * </p>
 * <p>
 * Description: BCcVertriebKanalModellSetEO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 01.10.2020 11:50
 */
@Entity
@Table(name = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ENTITY_NAME)
public class BCcVertriebKanalModellSetEO extends BCcCommonPersistentEO implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_VERTRIEB_KANAL_MODELL_SET__NAME, unique = true)
	private Long idVertriebKanalModellSet;

	@Nullable(BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_MODELL_SET__NULLABLE)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@Nullable(BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_VERTRIEB_KANAL__NULLABLE)
	@Column(name = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_VERTRIEB_KANAL__NAME)
	private Long idVertriebKanal;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_VERTRIEB_KANAL__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.VERTRIEB_KANAL_MODELL_SET_ENTITY.ID_VERTRIEB_KANAL__NULLABLE)
	private BCcVertriebKanalEO vertriebKanal;


	/**
	 * Constructs {@link BCcVertriebKanalEO}
	 */
	public BCcVertriebKanalModellSetEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdVertriebKanalModellSet();
	}

	/**
	 * @return the idDistrikt
	 */
	public Long getIdVertriebKanalModellSet() {
		return idVertriebKanalModellSet;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}


	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @param aModellSet the modellSet
	 */
	public void setModellSet(BCcModellSetEO aModellSet) {
		modellSet = aModellSet;

		if (modellSet != null) {
			this.idModellSet = aModellSet.getId();
		}
		else {
			this.idModellSet = null;
		}
	}

	/**
	 * @return the idVertriebKanal
	 */
	public Long getIdVertriebKanal() {
		return idVertriebKanal;
	}

	/**
	 * @return the vertriebKanal
	 */
	public BCcVertriebKanalEO getVertriebKanal() {
		return vertriebKanal;
	}

	/**
	 * @param aVertriebKanal the vertriebKanal
	 */
	public void setVertriebKanal(BCcVertriebKanalEO aVertriebKanal) {
		vertriebKanal = aVertriebKanal;

		if (vertriebKanal != null) {
			this.idVertriebKanal = aVertriebKanal.getIdVertriebKanal();
		}
		else {
			this.idVertriebKanal = null;
		}
	}
}
