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
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgEOMetadata;

/**
 * <p>
 * Title: {@link BCcModellGruppeInModellSetEO}
 * </p>
 * <p>
 * Description: Modell gruppe in modell set EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2019 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Richard Lipka
 * @date 2/28/2019 10:32 AM
 */
@Entity
@Table(name = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.ENTITY_NAME)
public class BCcModellGruppeInModellSetEO extends BCcCommonPersistentEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.ID_MODELL_GRUPPE_IN_MODELL_SET__NAME, unique = true)
	private Long id;

	@Nullable(BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.ID_MODELL_SET__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.ID_MODELL_SET__NAME)
	private Long idModellSet;

	@Size(max = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.MODELL_GRUPPE_NAME__LENGTH)
	@Nullable(BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.MODELL_GRUPPE_NAME__NULLABLE)
	@Column(name = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.MODELL_GRUPPE_NAME__NAME)
	private String modellGruppeName;

	@OneToMany(mappedBy = BCcgEOMetadata.MODELL_IN_MODELL_SET_EO.MODELL_GRUPPE_EO, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private List<BCcModellInModellSetEO> modellList = new ArrayList<>();

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.ID_MODELL_SET__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.MODELL_GRUPPE_IN_MODELL_SET_ENTITY.ID_MODELL_SET__NULLABLE)
	private BCcModellSetEO modellSet;

	/**
	 * Default constructor
	 */
	public BCcModellGruppeInModellSetEO() {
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
	 * @return the idModellSet
	 */
	public Long getIdModellSet() {
		return idModellSet;
	}

	/**
	 * @return the modellGruppeName
	 */
	public String getModellGruppeName() {
		return modellGruppeName;
	}

	/**
	 * @param aModellGruppeName the modellGruppeName
	 */
	public void setModellGruppeName(String aModellGruppeName) {
		modellGruppeName = aModellGruppeName;
	}

	/**
	 * @return the modellList
	 */
	public List<BCcModellInModellSetEO> getModellList() {
		return modellList;
	}

	/**
	 * @param aModellList the modellList
	 */
	public void setModellList(List<BCcModellInModellSetEO> aModellList) {
		modellList = aModellList;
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
	}

}
