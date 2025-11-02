package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetMinAnzahlEO}
 * </p>
 * <p>
 * Description: Model set min anzahl
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 9:04 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.ENTITY_NAME)
public class BCcModellSetMinAnzahlEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.ID_MODELL_SET_MIN_ANZAHL__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.MIN_ANZAHL__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.MIN_ANZAHL__NAME)
	private Integer minAnzahl;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.ID_MODELL_SET_GRUPPE_STUFE__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.ID_MODELL_SET_GRUPPE_STUFE__NULLABLE)
	private BCcModellSetGruppeJvzStufeEO modellSetGruppeJvzStufe;

	@Nullable(BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_MIN_ANZAHL_ENTITY.MIN_ANZAHL_UNTERSCHIEDLICHER_MODELLE__NAME)
	private Integer minAnzahlUnterschiedlicherModelle;

	/**
	 * Default constructor
	 */
	public BCcModellSetMinAnzahlEO() {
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
	 * @return the minAnzahl
	 */
	public Integer getMinAnzahl() {
		return minAnzahl;
	}

	/**
	 * @return the modellSet
	 */
	public BCcModellSetEO getModellSet() {
		return modellSet;
	}

	/**
	 * @return the modellSetGruppeJvzStufe
	 */
	public BCcModellSetGruppeJvzStufeEO getModellSetGruppeJvzStufe() {
		return modellSetGruppeJvzStufe;
	}

	/**
	 * @return the minAnzahlUnterschiedlicherModelle
	 */
	public Integer getMinAnzahlUnterschiedlicherModelle() {
		return minAnzahlUnterschiedlicherModelle;
	}
}
