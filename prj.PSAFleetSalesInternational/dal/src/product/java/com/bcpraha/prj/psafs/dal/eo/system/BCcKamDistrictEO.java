package com.bcpraha.prj.psafs.dal.eo.system;

import java.util.ArrayList;
import java.util.Collection;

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

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.psafs.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.psafs.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.psafs.dal.eo.common.BCiLibraryItemEO;
import com.bcpraha.prj.psafs.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.psafs.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcKamDistrictEO}
 * </p>
 * <p>
 * Description: Kam district EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2020 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 18.08.2020 11:33
 */
@Entity
@Table(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.SEQUENCE_NAME)
})
public class BCcKamDistrictEO extends BCcCommonPersistentEO implements BCiMarketDependentEO, BCiLibraryItemEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_ID_NULLABLE, unique = true)
	private BCcDataId kamDistrictId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.MARKET_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.MARKET_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.MARKET_ID_NULLABLE)
	private BCcMarketEO market;

	@Nullable(BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_CODE_NULLABLE)
	@Size(max = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_CODE_LENGTH)
	@Column(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_CODE_FIELD_NAME, nullable = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_CODE_NULLABLE, length = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_CODE_LENGTH)
	private String kamDistrictCode;

	@Nullable(BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_NULLABLE)
	@Size(max = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_LENGTH)
	@Column(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_FIELD_NAME, nullable = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_NULLABLE, length = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.KAM_DISTRICT_NAME_LENGTH)
	private String kamDistrictName;

	@Nullable(BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.RESPONSIBLE_USER_ID_FIELD_NAME, nullable = BCcgMetadata.LSY_KAM_DISTRICT_ENTITY.RESPONSIBLE_USER_ID_NULLABLE)
	private BCcUserEO responsibleUser;

	@OneToMany(mappedBy = BCcgEntityMetadata.ZIP_KAM_DISTRICT_EO.KAM_DISTRICT, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcZipKamDistrictEO> zipKamDistrictCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcKamDistrictEO}
	 */
	public BCcKamDistrictEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return null;
	}

	/**
	 * @return the kamDistrictId
	 */
	public BCcDataId getKamDistrictId() {
		return kamDistrictId;
	}

	/**
	 * @return the market
	 */
	@Override
	public BCcMarketEO getMarket() {
		return market;
	}

	/**
	 * @param aMarket the market
	 */
	public void setMarket(BCcMarketEO aMarket) {
		market = aMarket;
	}

	@Override
	public BCcDataId getItemId() {
		return getKamDistrictId();
	}

	@Override
	public String getItemCode() {
		return getKamDistrictCode();
	}

	@Override
	public String getItemName() {
		return getKamDistrictName();
	}

	/**
	 * @return the kamDistrictCode
	 */
	public String getKamDistrictCode() {
		return kamDistrictCode;
	}

	/**
	 * @param aKamDistrictCode the kamDistrictCode
	 */
	public void setKamDistrictCode(String aKamDistrictCode) {
		kamDistrictCode = aKamDistrictCode;
	}

	/**
	 * @return the kamDistrictName
	 */
	public String getKamDistrictName() {
		return kamDistrictName;
	}

	/**
	 * @param aKamDistrictName the kamDistrictName
	 */
	public void setKamDistrictName(String aKamDistrictName) {
		kamDistrictName = aKamDistrictName;
	}

	/**
	 * @return the responsibleUser
	 */
	public BCcUserEO getResponsibleUser() {
		return responsibleUser;
	}

	/**
	 * @return the identifier of the responsible user
	 */
	public BCcDataId getResponsibleUserId() {
		if (responsibleUser == null) {
			return null;
		}
		return responsibleUser.getUserId();
	}

	/**
	 * @param aResponsibleUser the responsibleUser
	 */
	public void setResponsibleUser(BCcUserEO aResponsibleUser) {
		responsibleUser = aResponsibleUser;
	}

	/**
	 * @return the zipKamDistrictCollection
	 */
	public Collection<BCcZipKamDistrictEO> getZipKamDistrictCollection() {
		return zipKamDistrictCollection;
	}
}
