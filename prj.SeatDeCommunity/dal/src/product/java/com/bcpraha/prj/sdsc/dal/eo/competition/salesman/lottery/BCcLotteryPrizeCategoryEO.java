package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery;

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
import javax.persistence.OrderBy;
import javax.persistence.Table;

import org.hibernate.annotations.GenericGenerator;
import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.common.BCiSortableEO;
import com.bcpraha.prj.sdsc.dal.eo.resource.BCcImageEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcLotteryPrizeCategoryEO}
 * </p>
 * <p>
 * Description: Lottery prize category EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2012 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author Roman Kunovsky
 * @version $Rev: 2526 $
 * @date 10.9.2012 14:00:58
 */

@Entity
@Table(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.ENTITY_NAME)
@GenericGenerator(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SEQUENCE_NAME, strategy = BCcCommonPersistentEO.SEQUENCE_STRATEGY, parameters = {
		@Parameter(name = BCcCommonPersistentEO.SEQUENCE_NAME, value = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SEQUENCE_NAME)
})
public class BCcLotteryPrizeCategoryEO extends BCcCommonPersistentEO implements BCiSortableEO {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SEQUENCE_NAME)
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PRIZE_CATEGORY_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPrizeCategoryId;

	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	private BCcLotteryPeriodEO lotteryPeriod;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NAME_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NAME_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NAME_LENGTH)
	private String prizeCategoryName;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_CODE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_CODE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_CODE_LENGTH)
	private String prizeCategoryCode;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	private BCcImageEO prizeCategoryImage;

	@Nullable(BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	@ManyToOne(fetch = FetchType.LAZY, optional = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.WON_PRIZE_CATEGORY_IMAGE_ID_NULLABLE)
	private BCcImageEO wonPrizeCategoryImage;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_X_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_X_NULLABLE)
	private Integer prizeCategoryImageX;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_Y_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_IMAGE_Y_NULLABLE)
	private Integer prizeCategoryImageY;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_DESCRIPTION_LENGTH)
	private String prizeCategoryDescription;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_TITLE_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_TITLE_LENGTH)
	private String prizeWinnerTitle;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_WINNER_DESCRIPTION_LENGTH)
	private String prizeWinnerDescription;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_EXTRA_DRAW_PRIZE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_EXTRA_DRAW_PRIZE_NULLABLE)
	private boolean isExtraDrawPrize;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_FIRST_WIN_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.IS_FIRST_WIN_NULLABLE)
	private boolean isFirstWin;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_TOTAL_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_TOTAL_COUNT_NULLABLE)
	private Integer prizeTotalCount;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.BUSINESS_SALESMAN_PRIZE_COUNT_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.BUSINESS_SALESMAN_PRIZE_COUNT_NULLABLE)
	private Integer businessSalesmanPrizeTotalCount;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SALESMAN_POSSIBLE_WINS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SALESMAN_POSSIBLE_WINS_NULLABLE)
	private Integer salesmanPossibleWins;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.MINIMAL_COINS_FOR_WIN_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	private Integer minimalCoinsForWin;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.MINIMAL_NO_WINNING_DRAWS_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	private Integer minimalNoWinningDraws;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.VISIBLE_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.VISIBLE_NULLABLE)
	private boolean visible;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NUMBER_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.PRIZE_CATEGORY_NUMBER_NULLABLE)
	private Integer prizeCategoryNumber;

	@Column(name = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SORT_ORDER_FIELD_NAME, nullable = BCcgMetadata.DSC_LOTTERY_PRIZE_CATEGORY_ENTITY.SORT_ORDER_NULLABLE)
	private Integer sortOrder;

	@OneToMany(mappedBy = BCcgEntityMetadata.LOTTERY_PRIZE_EO.LOTTERY_PRIZE_CATEGORY, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	@OrderBy(value = BCcgEntityMetadata.LOTTERY_PRIZE_EO.SORT_ORDER)
	private final Collection<BCcLotteryPrizeEO> lotteryPrizeCollection = new ArrayList<>();

	/**
	 * Constructs {@link BCcLotteryPrizeCategoryEO}
	 */
	public BCcLotteryPrizeCategoryEO() {
		super();
	}

	/**
	 * {@inheritDoc}
	 *
	 * @see com.bcpraha.common.hibernate.eo.BCcAbstractCommonEO#getBusinessKey()
	 */
	@Override
	protected Object getBusinessKey() {
		return getLotteryPrizeCategoryId();
	}

	/**
	 * @return the trophyPrizeCategoryId
	 */
	public BCcDataId getLotteryPrizeCategoryId() {
		return lotteryPrizeCategoryId;
	}

	/**
	 * @return the lotteryPeriod
	 */
	public BCcLotteryPeriodEO getLotteryPeriod() {
		return lotteryPeriod;
	}

	/**
	 * @param aLotteryPeriod the lotteryPeriod to set
	 */
	public void setLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriod) {
		lotteryPeriod = aLotteryPeriod;
	}

	/**
	 * @return the prizeCategoryName
	 */
	public String getPrizeCategoryName() {
		return prizeCategoryName;
	}

	/**
	 * @param aPrizeCategoryName the prizeCategoryName to set
	 */
	public void setPrizeCategoryName(String aPrizeCategoryName) {
		prizeCategoryName = aPrizeCategoryName;
	}

	/**
	 * @return the prizeCategoryCode
	 */
	public String getPrizeCategoryCode() {
		return prizeCategoryCode;
	}

	/**
	 * @param aPrizeCategoryCode the prizeCategoryCode to set
	 */
	public void setPrizeCategoryCode(String aPrizeCategoryCode) {
		prizeCategoryCode = aPrizeCategoryCode;
	}

	/**
	 * Getter for property 'prizeCategoryImage'.
	 *
	 * @return Value for property 'prizeCategoryImage'.
	 */
	public BCcImageEO getPrizeCategoryImage() {
		return prizeCategoryImage;
	}

	/**
	 * Setter for property 'prizeCategoryImage'.
	 *
	 * @param aPrizeCategoryImage Value to set for property 'prizeCategoryImage'.
	 */
	public void setPrizeCategoryImage(BCcImageEO aPrizeCategoryImage) {
		prizeCategoryImage = aPrizeCategoryImage;
	}

	/**
	 * Getter for property 'wonPrizeCategoryImage'.
	 *
	 * @return Value for property 'wonPrizeCategoryImage'.
	 */
	public BCcImageEO getWonPrizeCategoryImage() {
		return wonPrizeCategoryImage;
	}

	/**
	 * Setter for property 'wonPrizeCategoryImage'.
	 *
	 * @param aWonPrizeCategoryImage Value to set for property 'wonPrizeCategoryImage'.
	 */
	public void setWonPrizeCategoryImage(BCcImageEO aWonPrizeCategoryImage) {
		wonPrizeCategoryImage = aWonPrizeCategoryImage;
	}

	/**
	 * @return the prize category image X - coordinate
	 */
	public Integer getPrizeCategoryImageX() {
		return prizeCategoryImageX;
	}

	/**
	 * @param aPrizeCategoryImageX the prize category image X - coordinate
	 */
	public void setPrizeCategoryImageX(Integer aPrizeCategoryImageX) {
		prizeCategoryImageX = aPrizeCategoryImageX;
	}

	/**
	 * @return the prize category image Y - coordinate
	 */
	public Integer getPrizeCategoryImageY() {
		return prizeCategoryImageY;
	}

	/**
	 * @param aPrizeCategoryImageY the prize category image Y - coordinate
	 */
	public void setPrizeCategoryImageY(Integer aPrizeCategoryImageY) {
		prizeCategoryImageY = aPrizeCategoryImageY;
	}

	/**
	 * @return the prize category description
	 */
	public String getPrizeCategoryDescription() {
		return prizeCategoryDescription;
	}

	/**
	 * @param aPrizeCategoryDescription the prize category description
	 */
	public void setPrizeCategoryDescription(String aPrizeCategoryDescription) {
		prizeCategoryDescription = aPrizeCategoryDescription;
	}

	/**
	 * @return the prizeWinnerTitle
	 */
	public String getPrizeWinnerTitle() {
		return prizeWinnerTitle;
	}

	/**
	 * @param aPrizeWinnerTitle the prizeWinnerTitle to set
	 */
	public void setPrizeWinnerTitle(String aPrizeWinnerTitle) {
		prizeWinnerTitle = aPrizeWinnerTitle;
	}

	/**
	 * Getter for property 'prizeWinnerDescription'.
	 *
	 * @return Value for property 'prizeWinnerDescription'.
	 */
	public String getPrizeWinnerDescription() {
		return prizeWinnerDescription;
	}

	/**
	 * Setter for property 'prizeWinnerDescription'.
	 *
	 * @param aPrizeWinnerDescription Value to set for property 'prizeWinnerDescription'.
	 */
	public void setPrizeWinnerDescription(String aPrizeWinnerDescription) {
		prizeWinnerDescription = aPrizeWinnerDescription;
	}

	/**
	 * @return the extra draw prize
	 */
	public boolean isExtraDrawPrize() {
		return isExtraDrawPrize;
	}

	/**
	 * @param aExtraDrawPrize the extra draw prize
	 */
	public void setExtraDrawPrize(boolean aExtraDrawPrize) {
		isExtraDrawPrize = aExtraDrawPrize;
	}

	/**
	 * @return the first win
	 */
	public boolean isFirstWin() {
		return isFirstWin;
	}

	/**
	 * @param aFirstWin the first win
	 */
	public void setFirstWin(boolean aFirstWin) {
		isFirstWin = aFirstWin;
	}

	/**
	 * @return the prizeTotalCount
	 */
	public Integer getPrizeTotalCount() {
		return prizeTotalCount;
	}

	/**
	 * @param aPrizeTotalCount the prizeTotalCount to set
	 */
	public void setPrizeTotalCount(Integer aPrizeTotalCount) {
		prizeTotalCount = aPrizeTotalCount;
	}

	/**
	 * Gets businessSalesmanPrizeTotalCount
	 *
	 * @return businessSalesmanPrizeTotalCount
	 */
	public Integer getBusinessSalesmanPrizeTotalCount() {
		return businessSalesmanPrizeTotalCount;
	}

	/**
	 * Sets businessSalesmanPrizeTotalCount
	 *
	 * @param aBusinessSalesmanPrizeTotalCount businessSalesmanPrizeTotalCount
	 */
	public void setBusinessSalesmanPrizeTotalCount(Integer aBusinessSalesmanPrizeTotalCount) {
		businessSalesmanPrizeTotalCount = aBusinessSalesmanPrizeTotalCount;
	}

	/**
	 * @return the salesmanPossibleWins
	 */
	public Integer getSalesmanPossibleWins() {
		return salesmanPossibleWins;
	}

	/**
	 * @param aSalesmanPossibleWins the salesmanPossibleWins to set
	 */
	public void setSalesmanPossibleWins(Integer aSalesmanPossibleWins) {
		salesmanPossibleWins = aSalesmanPossibleWins;
	}

	/**
	 * @return the minimal coins for win
	 */
	public Integer getMinimalCoinsForWin() {
		return minimalCoinsForWin;
	}

	/**
	 * @param aMinimalCoinsForWin the minimal coins for win
	 */
	public void setMinimalCoinsForWin(Integer aMinimalCoinsForWin) {
		minimalCoinsForWin = aMinimalCoinsForWin;
	}

	/**
	 * @return the minimal no winning draws
	 */
	public Integer getMinimalNoWinningDraws() {
		return minimalNoWinningDraws;
	}

	/**
	 * @param aMinimalNoWinningDraws the minimal no winning draws
	 */
	public void setMinimalNoWinningDraws(Integer aMinimalNoWinningDraws) {
		minimalNoWinningDraws = aMinimalNoWinningDraws;
	}

	/**
	 * @return the visible
	 */
	public boolean isVisible() {
		return visible;
	}

	/**
	 * @param aVisible the visible to set
	 */
	public void setVisible(boolean aVisible) {
		visible = aVisible;
	}

	/**
	 * @return the prizeCategoryNumber
	 */
	public Integer getPrizeCategoryNumber() {
		return prizeCategoryNumber;
	}

	/**
	 * @param aPrizeCategoryNumber the prizeCategoryNumber to set
	 */
	public void setPrizeCategoryNumber(Integer aPrizeCategoryNumber) {
		prizeCategoryNumber = aPrizeCategoryNumber;
	}

	/**
	 * @return the sortOrder
	 */
	public Integer getSortOrder() {
		return sortOrder;
	}

	/**
	 * @param aSortOrder the sortOrder to set
	 */
	public void setSortOrder(Integer aSortOrder) {
		sortOrder = aSortOrder;
	}

	/**
	 * @return the lotteryPrizeCollection
	 */
	public Collection<BCcLotteryPrizeEO> getLotteryPrizeCollection() {
		return lotteryPrizeCollection;
	}

}
