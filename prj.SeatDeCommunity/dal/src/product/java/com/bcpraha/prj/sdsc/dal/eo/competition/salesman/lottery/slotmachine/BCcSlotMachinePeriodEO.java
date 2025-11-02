package com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.slotmachine;

import java.util.ArrayList;
import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.validation.constraints.Min;

import org.hibernate.annotations.Parameter;
import org.hibernate.annotations.Type;

import com.bcpraha.common.common.datamng.BCcDataId;
import com.bcpraha.common.common.datamng.annotation.Nullable;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineMode;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachinePeriodState;
import com.bcpraha.prj.sdsc.bl.common.competition.BCnSlotMachineTheme;
import com.bcpraha.prj.sdsc.dal.common.BCcCommonDataIdUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcSlotMachineModeEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcSlotMachinePeriodStateEnumUserType;
import com.bcpraha.prj.sdsc.dal.common.competition.BCcSlotMachineThemeEnumUserType;
import com.bcpraha.prj.sdsc.dal.eo.common.BCcCommonPersistentEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCcLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.eo.competition.salesman.lottery.BCiCoinBasedLotteryPeriodEO;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgEntityMetadata;
import com.bcpraha.prj.sdsc.dal.metadata.BCcgMetadata;

/**
 * <p>
 * Title: {@link BCcSlotMachinePeriodEO}
 * </p>
 * <p>
 * Description: Slot machine period EO
 * </p>
 * <p>
 * Copyright: Copyright (c) 2017 Baader Computer
 * </p>
 * <p>
 * Company: Baader Computer
 * </p>
 *
 * @author simon.kohout
 * @date 28.08.2017 10:18
 */
@Entity
@Table(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.ENTITY_NAME)
public class BCcSlotMachinePeriodEO extends BCcCommonPersistentEO implements BCiCoinBasedLotteryPeriodEO {

	@Id
	@Type(type = BCcCommonDataIdUserType.PATH, parameters = @Parameter(name = BCcCommonDataIdUserType.ROOT_FIELD, value = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_ROOT_PRIMARY_KEY))
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE, unique = true)
	private BCcDataId lotteryPeriodId;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@OneToOne(fetch = FetchType.EAGER, optional = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.LOTTERY_PERIOD_ID_NULLABLE)
	private BCcLotteryPeriodEO lotteryPeriod;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_INFO_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_INFO_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_INFO_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_INFO_ID_NULLABLE)
	private BCcSlotMachineInfoEO slotMachineInfo;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PANEL_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PANEL_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PANEL_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PANEL_ID_NULLABLE)
	private BCcSlotMachinePanelEO slotMachinePanel;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_OVERVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_OVERVIEW_ID_NULLABLE)
	private BCcSlotMachineOverviewEO slotMachineOverview;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.CURRENT_PRIZE_OVERVIEW_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.CURRENT_PRIZE_OVERVIEW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.CURRENT_PRIZE_OVERVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.CURRENT_PRIZE_OVERVIEW_ID_NULLABLE)
	private BCcSlotMachinePrizeOverviewEO currentSlotMachinePrizeOverview;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.WON_PRIZE_OVERVIEW_ID_NULLABLE)
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL, optional = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.WON_PRIZE_OVERVIEW_ID_NULLABLE)
	@JoinColumn(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.WON_PRIZE_OVERVIEW_ID_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.WON_PRIZE_OVERVIEW_ID_NULLABLE)
	private BCcSlotMachinePrizeOverviewEO wonSlotMachinePrizeOverview;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.IS_WON_PRIZE_OVERVIEW_ACTIVE_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.IS_WON_PRIZE_OVERVIEW_ACTIVE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.IS_WON_PRIZE_OVERVIEW_ACTIVE_NULLABLE)
	private boolean wonSlotMachinePrizeOverviewActive;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PERIOD_STATE_NULLABLE)
	@Type(type = BCcSlotMachinePeriodStateEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PERIOD_STATE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_PERIOD_STATE_NULLABLE)
	private BCnSlotMachinePeriodState slotMachinePeriodState;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_MODE_NULLABLE)
	@Type(type = BCcSlotMachineModeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_MODE_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_MODE_NULLABLE)
	private BCnSlotMachineMode slotMachineMode;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_THEME_NULLABLE)
	@Type(type = BCcSlotMachineThemeEnumUserType.PATH)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_THEME_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.SLOT_MACHINE_THEME_NULLABLE)
	private BCnSlotMachineTheme slotMachineTheme;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.COINS_PER_ATTEMPT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.COINS_PER_ATTEMPT_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.COINS_PER_ATTEMPT_NULLABLE)
	private Integer coinsPerAttempt;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.EXTRA_COINS_PER_EXTRA_ATTEMPT_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.EXTRA_COINS_PER_EXTRA_ATTEMPT_NULLABLE)
	private Integer extraCoinsPerExtraAttempt;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MINIMAL_COINS_FOR_WIN_NULLABLE)
	private Integer minimalCoinsForWin;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MINIMAL_NO_WINNING_DRAWS_NULLABLE)
	private Integer minimalNoWinningDraws;

	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MAXIMAL_DRAWS_PER_DAY_NULLABLE)
	private Integer maximalDrawsPerDay;

	@Min(1)
	@Nullable(BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_NULLABLE)
	@Column(name = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_FIELD_NAME, nullable = BCcgMetadata.DSC_SLOT_MACHINE_PERIOD_ENTITY.MAXIMAL_WON_PRIZES_NULLABLE)
	private Integer maximalWonPrizes;

	@OneToMany(mappedBy = BCcgEntityMetadata.SLOT_MACHINE_PREVIEW_EO.SLOT_MACHINE_PERIOD, fetch = FetchType.LAZY, cascade = CascadeType.ALL)
	private final Collection<BCcSlotMachinePreviewEO> slotMachinePreviewCollection = new ArrayList<>();

	@Override
	protected Object getBusinessKey() {
		return getLotteryPeriodId();
	}

	/**
	 * Getter for property 'lotteryPeriodId'.
	 *
	 * @return Value for property 'lotteryPeriodId'.
	 */
	public BCcDataId getLotteryPeriodId() {
		return lotteryPeriodId;
	}

	/**
	 * Getter for property 'lotteryPeriod'.
	 *
	 * @return Value for property 'lotteryPeriod'.
	 */
	public BCcLotteryPeriodEO getLotteryPeriod() {
		return lotteryPeriod;
	}

	/**
	 * Setter for property 'lotteryPeriod'.
	 *
	 * @param aLotteryPeriod Value to set for property 'lotteryPeriod'.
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
	 * Getter for property 'slotMachineInfo'.
	 *
	 * @return Value for property 'slotMachineInfo'.
	 */
	public BCcSlotMachineInfoEO getSlotMachineInfo() {
		return slotMachineInfo;
	}

	/**
	 * Setter for property 'slotMachineInfo'.
	 *
	 * @param aSlotMachineInfo Value to set for property 'slotMachineInfo'.
	 */
	public void setSlotMachineInfo(BCcSlotMachineInfoEO aSlotMachineInfo) {
		slotMachineInfo = aSlotMachineInfo;
	}

	/**
	 * Getter for property 'slotMachinePanel'.
	 *
	 * @return Value for property 'slotMachinePanel'.
	 */
	public BCcSlotMachinePanelEO getSlotMachinePanel() {
		return slotMachinePanel;
	}

	/**
	 * Setter for property 'slotMachinePanel'.
	 *
	 * @param aSlotMachinePanel Value to set for property 'slotMachinePanel'.
	 */
	public void setSlotMachinePanel(BCcSlotMachinePanelEO aSlotMachinePanel) {
		slotMachinePanel = aSlotMachinePanel;
	}

	/**
	 * Getter for property 'slotMachineOverview'.
	 *
	 * @return Value for property 'slotMachineOverview'.
	 */
	public BCcSlotMachineOverviewEO getSlotMachineOverview() {
		return slotMachineOverview;
	}

	/**
	 * Setter for property 'slotMachineOverview'.
	 *
	 * @param aSlotMachineOverview Value to set for property 'slotMachineOverview'.
	 */
	public void setSlotMachineOverview(BCcSlotMachineOverviewEO aSlotMachineOverview) {
		slotMachineOverview = aSlotMachineOverview;
	}

	/**
	 * @return the currentSlotMachinePrizeOverview
	 */
	public BCcSlotMachinePrizeOverviewEO getCurrentSlotMachinePrizeOverview() {
		return currentSlotMachinePrizeOverview;
	}

	/**
	 * @param aCurrentSlotMachinePrizeOverview the currentSlotMachinePrizeOverview to set
	 */
	public void setCurrentSlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aCurrentSlotMachinePrizeOverview) {
		currentSlotMachinePrizeOverview = aCurrentSlotMachinePrizeOverview;
	}

	/**
	 * @return the wonSlotMachinePrizeOverview
	 */
	public BCcSlotMachinePrizeOverviewEO getWonSlotMachinePrizeOverview() {
		return wonSlotMachinePrizeOverview;
	}

	/**
	 * @param aWonSlotMachinePrizeOverview the wonSlotMachinePrizeOverview to set
	 */
	public void setWonSlotMachinePrizeOverview(BCcSlotMachinePrizeOverviewEO aWonSlotMachinePrizeOverview) {
		wonSlotMachinePrizeOverview = aWonSlotMachinePrizeOverview;
	}

	/**
	 * @return indicates whether the "won" slot machine prize overview is active
	 */
	public boolean isWonSlotMachinePrizeOverviewActive() {
		return wonSlotMachinePrizeOverviewActive;
	}

	/**
	 * @param aWonSlotMachinePrizeOverviewActive indicates whether the "won" slot machine prize overview is active
	 */
	public void setWonSlotMachinePrizeOverviewActive(boolean aWonSlotMachinePrizeOverviewActive) {
		wonSlotMachinePrizeOverviewActive = aWonSlotMachinePrizeOverviewActive;
	}

	/**
	 * Getter for property 'slotMachinePeriodState'.
	 *
	 * @return Value for property 'slotMachinePeriodState'.
	 */
	public BCnSlotMachinePeriodState getSlotMachinePeriodState() {
		return slotMachinePeriodState;
	}

	/**
	 * Setter for property 'slotMachinePeriodState'.
	 *
	 * @param aSlotMachinePeriodState Value to set for property 'slotMachinePeriodState'.
	 */
	public void setSlotMachinePeriodState(BCnSlotMachinePeriodState aSlotMachinePeriodState) {
		slotMachinePeriodState = aSlotMachinePeriodState;
	}

	/**
	 * @return the slot machine mode
	 */
	public BCnSlotMachineMode getSlotMachineMode() {
		return slotMachineMode;
	}

	/**
	 * @param aSlotMachineMode the slot machine mode
	 */
	public void setSlotMachineMode(BCnSlotMachineMode aSlotMachineMode) {
		slotMachineMode = aSlotMachineMode;
	}

	/**
	 * @return the slot machine theme
	 */
	public BCnSlotMachineTheme getSlotMachineTheme() {
		return slotMachineTheme;
	}

	/**
	 * @param aSlotMachineTheme the slot machine theme
	 */
	public void setSlotMachineTheme(BCnSlotMachineTheme aSlotMachineTheme) {
		slotMachineTheme = aSlotMachineTheme;
	}

	/**
	 * @return the coinsPerAttempt
	 */
	public Integer getCoinsPerAttempt() {
		return coinsPerAttempt;
	}

	/**
	 * @param aCoinsPerAttempt the coinsPerAttempt to set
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
	 * @param aExtraCoinsPerExtraAttempt the extraCoinsPerExtraAttempt to set
	 */
	public void setExtraCoinsPerExtraAttempt(Integer aExtraCoinsPerExtraAttempt) {
		extraCoinsPerExtraAttempt = aExtraCoinsPerExtraAttempt;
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
	 * @return the maximal draws per day
	 */
	public Integer getMaximalDrawsPerDay() {
		return maximalDrawsPerDay;
	}

	/**
	 * @param aMaximalDrawsPerDay the maximal draws per day
	 */
	public void setMaximalDrawsPerDay(Integer aMaximalDrawsPerDay) {
		maximalDrawsPerDay = aMaximalDrawsPerDay;
	}

	/**
	 * @return the number of maximal won prizes
	 */
	public Integer getMaximalWonPrizes() {
		return maximalWonPrizes;
	}

	/**
	 * @param aMaximalWonPrizes the number of maximal won prizes
	 */
	public void setMaximalWonPrizes(Integer aMaximalWonPrizes) {
		maximalWonPrizes = aMaximalWonPrizes;
	}

	/**
	 * @return the slot machine preview collection
	 */
	public Collection<BCcSlotMachinePreviewEO> getSlotMachinePreviewCollection() {
		return slotMachinePreviewCollection;
	}
}
