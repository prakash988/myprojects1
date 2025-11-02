package com.bcpraha.prj.psafs.dal.eo.car;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.validation.constraints.Size;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.car.extsys.BCcExternalCarBrandEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiExternalLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcCarBrandEO}
 * </p>
 * <p>
 * Description: Car brand EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 133 $
 * @date 13.12.2020 21:42:58
 */

@Entity
@Table(name = BCcgMetadata.LCA_CAR_BRAND_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LCA_CAR_BRAND_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LCA_CAR_BRAND_ENTITY.SEQUENCE_NAME)
})
public class BCcCarBrandEO extends BCcCommonPersistentEO implements BCiExternalLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LCA_CAR_BRAND_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_ID_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_ID_NULLABLE, unique = true)
	private BCcDataId carBrandId;

	@Nullable(BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_CODE_LENGTH)
	private String carBrandCode;

	@Nullable(BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_NULLABLE, length = BCcgMetadata.LCA_CAR_BRAND_ENTITY.CAR_BRAND_NAME_LENGTH)
	private String carBrandName;

	@Nullable(BCcgMetadata.LCA_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LCA_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_CODE_LENGTH)
	@Column(name = BCcgMetadata.LCA_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_CODE_FIELD_NAME, nullable = BCcgMetadata.LCA_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_CODE_NULLABLE, length = BCcgMetadata.LCA_CAR_BRAND_ENTITY.EXTERNAL_CAR_BRAND_CODE_LENGTH)
	private String externalCarBrandCode;

	@OneToMany(mappedBy = BCcgEntityMetadata.CAR_BRAND_CONFIGURATION_EO.CAR_BRAND, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcCarBrandConfigurationEO> carBrandConfigurationCollection = new ArrayList<>();

	@OneToMany(mappedBy = BCcgEntityMetadata.EXTERNAL_CAR_BRAND_EO.CAR_BRAND, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcExternalCarBrandEO> externalCarBrandCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcCarBrandEO}
	 */
	public BCcCarBrandEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return getCarBrandId();
	}

	@Override
	public BCcDataId getItemId() {
		return getCarBrandId();
	}

	@Override
	public String getItemCode() {
		return getCarBrandCode();
	}

	@Override
	public String getItemName() {
		return getCarBrandName();
	}

	@Override
	public String getExternalItemCode() {
		return getExternalCarBrandCode();
	}

	/**
	 * @return the carBrandId
	 */
	public BCcDataId getCarBrandId() {
		return carBrandId;
	}

	/**
	 * @return the carBrandCode
	 */
	public String getCarBrandCode() {
		return carBrandCode;
	}

	/**
	 * @param aCarBrandCode the carBrandCode
	 */
	public void setCarBrandCode(String aCarBrandCode) {
		carBrandCode = aCarBrandCode;
	}

	/**
	 * @return the carBrandName
	 */
	public String getCarBrandName() {
		return carBrandName;
	}

	/**
	 * @param aCarBrandName the carBrandName
	 */
	public void setCarBrandName(String aCarBrandName) {
		carBrandName = aCarBrandName;
	}

	/**
	 * @return the externalCarBrandCode
	 */
	public String getExternalCarBrandCode() {
		return externalCarBrandCode;
	}

	/**
	 * @param aExternalCarBrandCode the externalCarBrandCode
	 */
	public void setExternalCarBrandCode(String aExternalCarBrandCode) {
		externalCarBrandCode = aExternalCarBrandCode;
	}

	/**
	 * @return the carBrandConfigurationCollection
	 */
	public Collection<BCcCarBrandConfigurationEO> getCarBrandConfigurationCollection() {
		return carBrandConfigurationCollection;
	}

	/**
	 * @return external car brand collection
	 */
	public Collection<BCcExternalCarBrandEO> getExternalCarBrandCollection() {
		return externalCarBrandCollection;
	}
}
