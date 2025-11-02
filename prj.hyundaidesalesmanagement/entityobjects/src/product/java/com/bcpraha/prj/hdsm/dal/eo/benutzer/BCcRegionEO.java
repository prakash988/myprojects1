package com.bcpraha.prj.hdsm.dal.eo.benutzer;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.hdsm.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.hdsm.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.hdsm.dal.metadata.BCcgDbMetadata;

/**
 * <p>
 * Title: {@link BCcRegionEO}
 * </p>
 * <p>
 * Description: Region EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2014 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 100 $
 * @date 27.2.2013 19:29:58
 */

@Entity
@Table(name = BCcgDbMetadata.REGION_ENTITY.ENTITY_NAME)
public class BCcRegionEO extends BCcCommonPersistentEO implements BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = BCcgDbMetadata.REGION_ENTITY.ID_REGION__NAME, unique = true)
	private Long idRegion;

	@Nullable(BCcgDbMetadata.REGION_ENTITY.NAME__NULLABLE)
	@Size(max = BCcgDbMetadata.REGION_ENTITY.NAME__LENGTH)
	@Column(name = BCcgDbMetadata.REGION_ENTITY.NAME__NAME)
	private String name;

	/**
	 * Constructs {@link BCcRegionEO}
	 */
	public BCcRegionEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getIdRegion();
	}

	/**
	 * @return the idRegion
	 */
	public Long getIdRegion() {
		return idRegion;
	}

	@Override
	public Long getItemId() {
		return getIdRegion();
	}

	@Override
	public String getItemCode() {
		return getName();
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}

	@Override
	public String getItemName() {
		return getName();
	}

	/**
	 * @param aName the name to set
	 */
	public void setName(String aName) {
		name = aName;
	}

}
