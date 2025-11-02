package com.bcpraha.prj.hdsm.dal.eo.benutzer;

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
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcDistriktEO}
 * </p>
 * <p>
 * Description: District EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2013 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 3176 $
 * @date 1.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgDbMetadata.DISTRIKT_ENTITY.ENTITY_NAME)
public class BCcDistriktEO extends BCcCommonPersistentEO implements BCiLibraryItemEO, Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.DISTRIKT_ENTITY.ID_DISTRIKT__NAME, unique = true)
	private Long idDistrikt;

	@Nullable(BCcgDbMetadata.DISTRIKT_ENTITY.CODE__NULLABLE)
	@Size(max = BCcgDbMetadata.DISTRIKT_ENTITY.CODE__LENGTH)
	@Column(name = BCcgDbMetadata.DISTRIKT_ENTITY.CODE__NAME)
	private String codeName;

	@Nullable(value = BCcgDbMetadata.DISTRIKT_ENTITY.ID_REGION__NULLABLE)
	@Column(name = BCcgDbMetadata.DISTRIKT_ENTITY.ID_REGION__NAME)
	private Long idRegion;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = BCcgDbMetadata.DISTRIKT_ENTITY.ID_REGION__NAME, insertable = false, updatable = false)
	@Nullable(value = BCcgDbMetadata.DISTRIKT_ENTITY.ID_REGION__NULLABLE)
	private BCcRegionEO region;

	/**
	 * Constructs {@link BCcDistriktEO}
	 */
	public BCcDistriktEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdDistrikt();
	}

	/**
	 * @return the idDistrikt
	 */
	public Long getIdDistrikt() {
		return idDistrikt;
	}

	@Override
	public Long getItemId() {
		return getIdDistrikt();
	}

	/**
	 * @return the codeName
	 */
	public String getCodeName() {
		return codeName;
	}

	@Override
	public String getItemCode() {
		return getCodeName();
	}

	/**
	 * @param aCodeName the codeName to set
	 */
	public void setCodeName(String aCodeName) {
		codeName = aCodeName;
	}

	@Override
	public String getItemName() {
		return getCodeName();
	}

	/**
	 * @return the idRegion
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	/**
	 * @param aIdRegion the idRegion
	 */
	public void setIdRegion(Long aIdRegion) {
		idRegion = aIdRegion;
	}

	/**
	 * @return the region
	 */
	public BCcRegionEO getRegion() {
		return region;
	}
}
