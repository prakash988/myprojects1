/**
 * Prize selection dialog view model
 *
 * @author simon.kohout
 * @since 10.08.2017
 */
Ext.define('SDSC.view.slotmachine.prize.PrizeSelectionDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscPrizeSelectionDialogViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'SDSC.i18n',
		'SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionDataOTOModel'
	],

	uses: [
		'BC.utils.RecordUtils',
		'SDSC.EnumMetadata'
	],

	formulas: {
		title: {
			bind: '{slotMachinePrizeSelectionData.' + SDSC.modelGen.lottery.slotmachine.SlotMachinePrizeSelectionDataOTOModel.metadata.prizeCategoryWinnerTitle.name + '}',
			get: function (title) {
				return title ? title : SDSC.i18n.text.KEY93
			}
		},
		dialogUi: {
			bind: '{slotMachineTheme}',
			get: function (slotMachineTheme) {
				return BC.utils.RecordUtils.idOf(slotMachineTheme) === SDSC.EnumMetadata.competition.SlotMachineTheme.constants.CUPRA.name ? 'dialog-window-ui-sm-cupra' : 'dialog-window-ui-sm-seat';
			}
		},
		prizeSelectionRadioUi: {
			bind: '{slotMachineTheme}',
			get: function (slotMachineTheme) {
				return BC.utils.RecordUtils.idOf(slotMachineTheme) === SDSC.EnumMetadata.competition.SlotMachineTheme.constants.CUPRA.name ? 'prize_selection_radio_sm_cupra' : 'prize_selection_radio_sm_seat';
			}
		},
		prizeParameterUi: {
			bind: '{slotMachineTheme}',
			get: function (slotMachineTheme) {
				return BC.utils.RecordUtils.idOf(slotMachineTheme) === SDSC.EnumMetadata.competition.SlotMachineTheme.constants.CUPRA.name ? 'prize_parameter_sm_cupra' : 'prize_parameter_sm_seat';
			}
		},
		buttonUi: {
			bind: '{slotMachineTheme}',
			get: function (slotMachineTheme) {
				return BC.utils.RecordUtils.idOf(slotMachineTheme) === SDSC.EnumMetadata.competition.SlotMachineTheme.constants.CUPRA.name ? 'dialog_button_sm_cupra' : 'dialog_button_sm_seat';
			}
		}
	},

	data: {
		lotteryDrawId: null,
		selectedPrizeData: null
	}
});
