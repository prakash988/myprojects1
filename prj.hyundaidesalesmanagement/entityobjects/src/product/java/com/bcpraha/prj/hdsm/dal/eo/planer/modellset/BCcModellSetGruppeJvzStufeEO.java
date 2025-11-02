package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcModellSetGruppeJvzStufeEO}
 * </p>
 * <p>
 * Description: Modell Set gruppe JVZ stufe EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 4:19 PM
 */
@Entity
@Table(name = BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.ENTITY_NAME)
public class BCcModellSetGruppeJvzStufeEO extends BCcCommonPersistentEO {


	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.ID_MODELL_SET_GRUPPE_JVZ_STUFE__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.ID_MODELL_SET_GRUPPE__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.ID_MODELL_SET_GRUPPE__NAME)
	private Long idModellSetGruppe;

	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.JVZ_VON__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.JVZ_VON__NAME)
	private Integer jvzVon;

	@Nullable(BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.JVZ_BIS__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_SET_GRUPPE_JVZ_STUFE_ENTITY.JVZ_BIS__NAME)
	private Integer jvzBis;

	@OneToMany(mappedBy = BCcgEOMetadata.MODELL_SET_MIN_ANZAHL_EO.MODELL_SET_GRUPPE_JVZ_STUFE, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcModellSetMinAnzahlEO> modellSetMinAnzahlList = new ArrayList<>();

	/**
	 * Default constructor
	 */
	public BCcModellSetGruppeJvzStufeEO() {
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
	 * @param aId the id
	 */
	public void setId(Long aId) {
		id = aId;
	}

	/**
	 * @return the jvzVon
	 */
	public Integer getJvzVon() {
		return jvzVon;
	}

	/**
	 * @param aJvzVon the jvzVon
	 */
	public void setJvzVon(Integer aJvzVon) {
		jvzVon = aJvzVon;
	}

	/**
	 * @return the jvzBis
	 */
	public Integer getJvzBis() {
		return jvzBis;
	}

	/**
	 * @param aJvzBis the jvzBis
	 */
	public void setJvzBis(Integer aJvzBis) {
		jvzBis = aJvzBis;
	}

	/**
	 * @return the idModellSetGruppe
	 */
	public Long getIdModellSetGruppe() {
		return idModellSetGruppe;
	}

	/**
	 * @param aIdModellSetGruppe the idModellSetGruppe
	 */
	public void setIdModellSetGruppe(Long aIdModellSetGruppe) {
		idModellSetGruppe = aIdModellSetGruppe;
	}

	/**
	 * @return the modellSetMinAnzahlList
	 */
	public List<BCcModellSetMinAnzahlEO> getModellSetMinAnzahlList() {
		return modellSetMinAnzahlList;
	}
}
