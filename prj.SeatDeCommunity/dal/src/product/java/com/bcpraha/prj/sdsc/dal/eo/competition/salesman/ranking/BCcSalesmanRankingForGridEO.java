package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.bl.common.salesman.BCnSalesmanStatus;
import com.bcpraha.prj.sdsc.bl.common.system.BCnUserState;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCiRankingEvaluationData;
import com.bcpraha.prj.sdsc.dal.common.salesman.BCcSalesmanStatusEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.system.BCcUserStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSalesmanRankingForGridEO}
 * </p>
 * <p>
 * Description: Salesman ranking for grid EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2018 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author roman.kunovsky
 * @date 15.12.2018 17:58:58
 */
@Entity
@Table(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcSalesmanRankingForGridEO extends BCcCommonEO implements BCiRankingEvaluationData {

	@Id
	private BCcSalesmanRankingForGridPrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.POSITION_FIELD_NAME, insertable = false, updatable = false)
	private Integer position;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.COMPETITION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId competitionId;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.COMPETITION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String competitionName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId saleEvaluationGroupId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanGroupDefinitionId;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALESMAN_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanGroupName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_SALESMAN_ENTITY.SALESMAN_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALESMAN_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DCM_MEMBER_ENTITY.MEMBER_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.MEMBER_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId memberId;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.PORTAL_USER_ID_FIELD_NAME, insertable = false, updatable = false)
	private Integer portalUserId;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.FIRST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String firstName;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.LAST_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String lastName;

	@Type(type = BCcUserStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.USER_STATE_FIELD_NAME, insertable = false, updatable = false)
	private BCnUserState userState;

	@Type(type = BCcSalesmanStatusEnumUserType.PATH)
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALESMAN_STATUS_FIELD_NAME, insertable = false, updatable = false)
	private BCnSalesmanStatus salesmanStatus;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.IS_AGREEMENT_ACCEPTED_FIELD_NAME, insertable = false, updatable = false)
	private boolean isAgreementAccepted;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DEALER_NUMBER_FIELD_NAME, insertable = false, updatable = false)
	private String dealerNumber;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DEALER_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String dealerName;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DEALER_STREET_FIELD_NAME, insertable = false, updatable = false)
	private String dealerStreet;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DEALER_CITY_FIELD_NAME, insertable = false, updatable = false)
	private String dealerCity;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DEALER_ZIP_FIELD_NAME, insertable = false, updatable = false)
	private String dealerZip;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.IS_A_DEALER_FIELD_NAME, insertable = false, updatable = false)
	private Boolean isADealer;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DISTRICT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId districtId;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.DISTRICT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String districtName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.REGION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId regionId;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.REGION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String regionName;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALES_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesCount;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALES_POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesPoints;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.SALES_COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesCoins;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.TOTAL_UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalUpe;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.TROPHY_POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer trophyPoints;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.TROPHY_COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer trophyCoins;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.TOTAL_POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalPoints;

	@Column(name = BCcgMetadata.V_SALESMAN_RANKING_FOR_GRID_ENTITY.TOTAL_COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalCoins;

	/**
	 * Construct {@link BCcSalesmanRankingForGridEO}
	 */
	public BCcSalesmanRankingForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
	}

	@Override
	public Integer getPosition() {
		return position;
	}

	/**
	 * @return the competitionId
	 */
	public BCcDataId getCompetitionId() {
		return competitionId;
	}

	/**
	 * @return the competitionName
	 */
	public String getCompetitionName() {
		return competitionName;
	}

	/**
	 * @return the saleEvaluationGroupId
	 */
	public BCcDataId getSaleEvaluationGroupId() {
		return saleEvaluationGroupId;
	}

	/**
	 * @return the salesmanGroupDefinitionId
	 */
	public BCcDataId getSalesmanGroupDefinitionId() {
		return salesmanGroupDefinitionId;
	}

	/**
	 * @return the salesmanGroupName
	 */
	public String getSalesmanGroupName() {
		return salesmanGroupName;
	}

	/**
	 * @return the salesmanId
	 */
	public BCcDataId getSalesmanId() {
		return salesmanId;
	}

	/**
	 * @return the memberId
	 */
	public BCcDataId getMemberId() {
		return memberId;
	}

	/**
	 * @return the portalUserId
	 */
	public Integer getPortalUserId() {
		return portalUserId;
	}

	/**
	 * @return the firstName
	 */
	public String getFirstName() {
		return firstName;
	}

	/**
	 * @return the lastName
	 */
	public String getLastName() {
		return lastName;
	}

	/**
	 * @return the userState
	 */
	public BCnUserState getUserState() {
		return userState;
	}

	/**
	 * @return the salesmanStatus
	 */
	public BCnSalesmanStatus getSalesmanStatus() {
		return salesmanStatus;
	}

	/**
	 * @return the agreementAccepted
	 */
	public boolean isAgreementAccepted() {
		return isAgreementAccepted;
	}

	/**
	 * @return the dealerNumber
	 */
	public String getDealerNumber() {
		return dealerNumber;
	}

	/**
	 * @return the dealerName
	 */
	public String getDealerName() {
		return dealerName;
	}

	/**
	 * @return the dealerStreet
	 */
	public String getDealerStreet() {
		return dealerStreet;
	}

	/**
	 * @return the dealerCity
	 */
	public String getDealerCity() {
		return dealerCity;
	}

	/**
	 * @return the dealerZip
	 */
	public String getDealerZip() {
		return dealerZip;
	}

	/**
	 * @return the ADealer
	 */
	public Boolean getIsADealer() {
		return isADealer;
	}

	/**
	 * @return the districtId
	 */
	public BCcDataId getDistrictId() {
		return districtId;
	}

	/**
	 * @return the districtName
	 */
	public String getDistrictName() {
		return districtName;
	}

	/**
	 * @return the regionId
	 */
	public BCcDataId getRegionId() {
		return regionId;
	}

	/**
	 * @return the regionName
	 */
	public String getRegionName() {
		return regionName;
	}

	/**
	 * @return the salesCount
	 */
	public Integer getSalesCount() {
		return salesCount;
	}

	/**
	 * @return the salesPoints
	 */
	public Integer getSalesPoints() {
		return salesPoints;
	}

	/**
	 * @return the salesCoins
	 */
	public Integer getSalesCoins() {
		return salesCoins;
	}

	/**
	 * @return the totalUpe
	 */
	public BigDecimal getTotalUpe() {
		return totalUpe;
	}

	/**
	 * @return the trophyPoints
	 */
	public Integer getTrophyPoints() {
		return trophyPoints;
	}

	/**
	 * @return the trophyCoins
	 */
	public Integer getTrophyCoins() {
		return trophyCoins;
	}

	/**
	 * @return the totalPoints
	 */
	public Integer getTotalPoints() {
		return totalPoints;
	}

	/**
	 * @return the totalCoins
	 */
	public Integer getTotalCoins() {
		return totalCoins;
	}

	@Override
	public BCcDataId getDataId() {
		return salesmanId;
	}

	@Override
	public Integer getCount() {
		return salesCount;
	}

	@Override
	public Integer getPoints() {
		return totalPoints;
	}

	@Override
	public BigDecimal getUpe() {
		return totalUpe;
	}

	@Override
	public Integer getCoins() {
		return totalCoins;
	}

	@Override
	public int compareTo(BCiRankingEvaluationData aRankingEvaluationData) {

		int result = position.compareTo(aRankingEvaluationData.getPosition());

		if (result == 0) {
			result = salesmanId.compareTo(aRankingEvaluationData.getDataId());
		}

		return result;
	}
}
