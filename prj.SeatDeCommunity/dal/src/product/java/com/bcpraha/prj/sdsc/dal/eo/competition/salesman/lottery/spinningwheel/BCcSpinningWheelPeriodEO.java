package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.spinningwheel;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Min;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelPeriodState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSpinningWheelTheme;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcSpinningWheelPeriodStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcSpinningWheelThemeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCiCoinBasedLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSpinningWheelPeriodEO}
 * </p>
 * <p>
 * Description: Spinning Wheel Period EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2024 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author dagmar.kalabova
 * @date 19.07.2024 15:47
 */
@Entity
@Table(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.ENTITY_NAME)
public class BCcSpinningWheelPeriodEO extends BCcCommonPersistentEO implements BCiCoinBasedLotteryPeriodEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPeriodId;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@OneToOne(fetch = FetchType.EAGER, optional = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	private BCcLotteryPeriodEO lotteryPeriod;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_PERIOD_STATE_NULLABLE)
	@Type(type = BCcSpinningWheelPeriodStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_PERIOD_STATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_PERIOD_STATE_NULLABLE)
	private BCnSpinningWheelPeriodState spinningWheelPeriodState;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_THEME_NULLABLE)
	@Type(type = BCcSpinningWheelThemeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_THEME_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SPINNING_WHEEL_THEME_NULLABLE)
	private BCnSpinningWheelTheme spinningWheelTheme;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.COINS_PER_ATTEMPT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.COINS_PER_ATTEMPT_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.COINS_PER_ATTEMPT_NULLABLE)
	private Integer coinsPerAttempt;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.EXTRA_COINS_PER_EXTRA_ATTEMPT_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE)
	private Integer extraCoinsPerExtraAttempt;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	private Integer minimalCoinsForWin;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	private Integer minimalNoWinningDraws;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_NULLABLE)
	private Integer maximalDrawsPerDay;

	@Min(1)
	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_NULLABLE)
	private Integer maximalWonPrizes;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TOP_LINE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TOP_LINE_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TOP_LINE_NULLABLE, length = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TOP_LINE_LENGTH)
	private String topLine;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_NULLABLE, length = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.TITLE_LENGTH)
	private String title;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SUBTITLE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SUBTITLE_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SUBTITLE_NULLABLE, length = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.SUBTITLE_LENGTH)
	private String subtitle;

	@Nullable(BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.DESCRIPTION_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.DESCRIPTION_FIELD_NAME, nullable = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.DESCRIPTION_NULLABLE, length = BCcgMetadata.DSC_SPINNING_WHEEL_PERIOD_ENTITY.DESCRIPTION_LENGTH)
	private String description;

	/**
	 * {@link BCcSpinningWheelPeriodEO}
	 */
	public BCcSpinningWheelPeriodEO() {
	}

	@Override
	protected Object getBusinessKey() {
		return getLotteryPeriodId();
	}

	/**
	 * Getter for property 'lotteryPeriodId'.
	 *
	 * @return the lotteryPeriodId
	 */
	public BCcDataId getLotteryPeriodId() {
		return lotteryPeriodId;
	}

	/**
	 * Getter for property 'lotteryPeriod'
	 *
	 * @return the lotteryPeriod
	 */
	public BCcLotteryPeriodEO getLotteryPeriod() {
		return lotteryPeriod;
	}

	/**
	 * Setter for property 'lotteryPeriod'
	 *
	 * @param aLotteryPeriod the lotteryPeriod
	 */
	public void setLotteryPeriod(BCcLotteryPeriodEO aLotteryPeriod) {
		lotteryPeriod = aLotteryPeriod;
		if (aLotteryPeriod == null) {
			this.lotteryPeriodId = null;
		}
		else {
			this.lotteryPeriodId = lotteryPeriod.getLotteryPeriodId();
		}
	}

	/**
	 * @return the spinningWheelPeriodState
	 */
	public BCnSpinningWheelPeriodState getSpinningWheelPeriodState() {
		return spinningWheelPeriodState;
	}

	/**
	 * @param aSpinningWheelPeriodState the spinningWheelPeriodState
	 */
	public void setSpinningWheelPeriodState(BCnSpinningWheelPeriodState aSpinningWheelPeriodState) {
		spinningWheelPeriodState = aSpinningWheelPeriodState;
	}

	/**
	 * @return the spinningWheelTheme
	 */
	public BCnSpinningWheelTheme getSpinningWheelTheme() {
		return spinningWheelTheme;
	}

	/**
	 * @param aSpinningWheelTheme the spinningWheelTheme
	 */
	public void setSpinningWheelTheme(BCnSpinningWheelTheme aSpinningWheelTheme) {
		spinningWheelTheme = aSpinningWheelTheme;
	}

	/**
	 * @return the coinsPerAttempt
	 */
	public Integer getCoinsPerAttempt() {
		return coinsPerAttempt;
	}

	/**
	 * @param aCoinsPerAttempt the coinsPerAttempt
	 */
	public void setCoinsPerAttempt(Integer aCoinsPerAttempt) {
		coinsPerAttempt = aCoinsPerAttempt;
	}

	/**
	 * @return the extraCoinsPerExtraAttempt
	 */
	public Integer getExtraCoinsPerExtraAttempt() {
		return extraCoinsPerExtraAttempt;
	}

	/**
	 * @param aExtraCoinsPerExtraAttempt the extraCoinsPerExtraAttempt
	 */
	public void setExtraCoinsPerExtraAttempt(Integer aExtraCoinsPerExtraAttempt) {
		extraCoinsPerExtraAttempt = aExtraCoinsPerExtraAttempt;
	}

	/**
	 * @return the minimalCoinsForWin
	 */
	public Integer getMinimalCoinsForWin() {
		return minimalCoinsForWin;
	}

	/**
	 * @param aMinimalCoinsForWin the minimalCoinsForWin
	 */
	public void setMinimalCoinsForWin(Integer aMinimalCoinsForWin) {
		minimalCoinsForWin = aMinimalCoinsForWin;
	}

	/**
	 * @return the minimalNoWinningDraws
	 */
	public Integer getMinimalNoWinningDraws() {
		return minimalNoWinningDraws;
	}

	/**
	 * @param aMinimalNoWinningDraws the minimalNoWinningDraws
	 */
	public void setMinimalNoWinningDraws(Integer aMinimalNoWinningDraws) {
		minimalNoWinningDraws = aMinimalNoWinningDraws;
	}

	/**
	 * @return the maximalDrawsPerDay
	 */
	public Integer getMaximalDrawsPerDay() {
		return maximalDrawsPerDay;
	}

	/**
	 * @param aMaximalDrawsPerDay the maximalDrawsPerDay
	 */
	public void setMaximalDrawsPerDay(Integer aMaximalDrawsPerDay) {
		maximalDrawsPerDay = aMaximalDrawsPerDay;
	}

	/**
	 * @return the maximalWonPrizes
	 */
	public Integer getMaximalWonPrizes() {
		return maximalWonPrizes;
	}

	/**
	 * @param aMaximalWonPrizes the maximalWonPrizes
	 */
	public void setMaximalWonPrizes(Integer aMaximalWonPrizes) {
		maximalWonPrizes = aMaximalWonPrizes;
	}

	/**
	 * @return the topLine
	 */
	public String getTopLine() {
		return topLine;
	}

	/**
	 * @param aTopLine the topLine
	 */
	public void setTopLine(String aTopLine) {
		topLine = aTopLine;
	}

	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param aTitle the title
	 */
	public void setTitle(String aTitle) {
		title = aTitle;
	}

	/**
	 * @return the subtitle
	 */
	public String getSubtitle() {
		return subtitle;
	}

	/**
	 * @param aSubtitle the subtitle
	 */
	public void setSubtitle(String aSubtitle) {
		subtitle = aSubtitle;
	}

	/**
	 * @return the description
	 */
	public String getDescription() {
		return description;
	}

	/**
	 * @param aDescription the description
	 */
	public void setDescription(String aDescription) {
		description = aDescription;
	}
}
