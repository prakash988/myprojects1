package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.ranking;

import java.math.BigDecimal;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcDistrictRankingForGridEO}
 * </p>
 * <p>
 * Description: District ranking for grid EO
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
@Table(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.ENTITY_NAME)
public class BCcDistrictRankingForGridEO extends BCcCommonEO {

	@Id
	private BCcDistrictRankingForGridPrimaryKeyEO primaryKey;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.POSITION_FIELD_NAME, insertable = false, updatable = false)
	private Integer position;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_COMPETITION_ENTITY.COMPETITION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.COMPETITION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId competitionId;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.COMPETITION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String competitionName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALE_EVALUATION_GROUP_ENTITY.SALE_EVALUATION_GROUP_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALE_EVALUATION_GROUP_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId saleEvaluationGroupId;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SALESMAN_GROUP_DEF_ENTITY.SALESMAN_GROUP_DEF_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALESMAN_GROUP_DEF_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId salesmanGroupDefinitionId;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALESMAN_GROUP_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String salesmanGroupName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_DISTRICT_ENTITY.DISTRICT_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.DISTRICT_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId districtId;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.DISTRICT_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String districtName;

	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSY_REGION_ENTITY.REGION_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.REGION_ID_FIELD_NAME, insertable = false, updatable = false)
	private BCcDataId regionId;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.REGION_NAME_FIELD_NAME, insertable = false, updatable = false)
	private String regionName;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALESMAN_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesmanCount;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALES_COUNT_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesCount;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALES_POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesPoints;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.SALES_COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer salesCoins;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.TOTAL_UPE_FIELD_NAME, insertable = false, updatable = false)
	private BigDecimal totalUpe;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.TROPHY_POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer trophyPoints;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.TROPHY_COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer trophyCoins;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.TOTAL_POINTS_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalPoints;

	@Column(name = BCcgMetadata.V_DISTRICT_RANKING_FOR_GRID_ENTITY.TOTAL_COINS_FIELD_NAME, insertable = false, updatable = false)
	private Integer totalCoins;

	/**
	 * Construct {@link BCcDistrictRankingForGridEO}
	 */
	public BCcDistrictRankingForGridEO() {
		super();
	}

	@Override
	protected Object getBusinessKey() {
		return primaryKey;
	}

	/**
	 * @return the position
	 */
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
	 * @return the salesmanCount
	 */
	public Integer getSalesmanCount() {
		return salesmanCount;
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
}
