package com.bcpraha.prj.hdsm.dal.eo.planer.modellset;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Immutable;

import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcVModellSetDefinitionEO}
 * </p>
 * <p>
 * Description: BCcVModellSetDefinition
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author tomas.vinkler
 * @date 12/3/2020 8:21 AM
 */
@Entity
@Immutable
@Table(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.ENTITY_NAME)
public class BCcVModellSetDefinitionEO extends BCcCommonEO {

	@Id
	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.ROW_NUMMER__NAME, unique = true)
	private Integer rowNummer;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.ID_MODELL_SET__NAME)
	private Long IdModellSet;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.ID_MODELL_SET_GRUPPE__NAME)
	private Long IdModellSetGruppe;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.JAHR__NAME)
	private Integer jahr;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.NUTZUNG_TYP__NAME)
	private String nutzungType;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.MODELL_SET_NAME__NAME)
	private String modellSetName;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.SORTIERUNG_INDEX__NAME)
	private Integer sortingIndex;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modelGruppeName;

	@Column(name = BCcgDbMetadata.V_MODELL_SET_DEFINITION_ENTITY.MODELL_NAME__NAME)
	private String modelName;

	/**
	 * Constructs {@link BCcVModellSetDefinitionEO}
	 */
	public BCcVModellSetDefinitionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getRowNummer();
	}

	/**
	 * @return the rowNummer
	 */
	public Integer getRowNummer() {
		return rowNummer;
	}

	/**
	 * @param aRowNummer the rowNummer
	 */
	public void setRowNummer(Integer aRowNummer) {
		rowNummer = aRowNummer;
	}

	/**
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return IdModellSet;
	}

	/**
	 * @param aIdModellSet the idModellSet
	 */
	public void setIdModellSet(Long aIdModellSet) {
		IdModellSet = aIdModellSet;
	}

	/**
	 * @return the idModellSetGruppe
	 */
	public Long getIdModellSetGruppe() {
		return IdModellSetGruppe;
	}

	/**
	 * @param aIdModellSetGruppe the idModellSetGruppe
	 */
	public void setIdModellSetGruppe(Long aIdModellSetGruppe) {
		IdModellSetGruppe = aIdModellSetGruppe;
	}

	/**
	 * @return the jahr
	 */
	public Integer getJahr() {
		return jahr;
	}

	/**
	 * @param aJahr the jahr
	 */
	public void setJahr(Integer aJahr) {
		jahr = aJahr;
	}

	/**
	 * @return the nutzungType
	 */
	public String getNutzungType() {
		return nutzungType;
	}

	/**
	 * @param aNutzungType the nutzungType
	 */
	public void setNutzungType(String aNutzungType) {
		nutzungType = aNutzungType;
	}

	/**
	 * @return the modellSetName
	 */
	public String getModellSetName() {
		return modellSetName;
	}

	/**
	 * @param aModellSetName the modellSetName
	 */
	public void setModellSetName(String aModellSetName) {
		modellSetName = aModellSetName;
	}

	/**
	 * @return the sortingIndex
	 */
	public Integer getSortingIndex() {
		return sortingIndex;
	}

	/**
	 * @param aSortingIndex the sortingIndex
	 */
	public void setSortingIndex(Integer aSortingIndex) {
		sortingIndex = aSortingIndex;
	}

	/**
	 * @return the modelGruppeName
	 */
	public String getModelGruppeName() {
		return modelGruppeName;
	}

	/**
	 * @param aModelGruppeName the modelGruppeName
	 */
	public void setModelGruppeName(String aModelGruppeName) {
		modelGruppeName = aModelGruppeName;
	}

	/**
	 * @return the modelName
	 */
	public String getModelName() {
		return modelName;
	}

	/**
	 * @param aModelName the modelName
	 */
	public void setModelName(String aModelName) {
		modelName = aModelName;
	}
}
