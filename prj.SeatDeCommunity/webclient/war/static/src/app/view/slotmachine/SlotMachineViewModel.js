/**
 * Slot machine view model
 *
 * @author simon.kohout
 * @since 02.08.2017
 */
Ext.define('SDSC.view.slotmachine.SlotMachineViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.EnumMetadata',
		'BC.utils.BehaviorUtils'
	],

	uses: [
		'BC.utils.RecordUtils',
		'SDSC.EnumMetadata'
	],

	stores: {},

	formulas: {

		playSlotMachineBehavior: {
			bind: {
				slotMachineData: '{slotMachineData}',
				slotMachineRun: '{slotMachineRun}'
			},
			get: function (data) {
				/**
				 *
				 * @type {SDSC.lottery.slotmachine.SlotMachineDataOTO}
				 */
				var slotMachineData = data.slotMachineData;

				var permission = slotMachineData.slotMachinePlayPermissionLevel,
					slotMachineRun = data.slotMachineRun;

				if (BC.EnumMetadata.permissionLevel.constants.ENABLED.name === permission) {
					return slotMachineRun === true ? BC.utils.BehaviorUtils.behaviors.DISABLED : BC.utils.BehaviorUtils.behaviors.ENABLED;

				} else {
					return BC.utils.BehaviorUtils.behaviors[permission];
				}
			}
		},
		playFreeSlotMachineBehavior: {
			bind: {
				slotMachineData: '{slotMachineData}',
				slotMachineRun: '{slotMachineRun}'
			},
			get: function (data) {
				/**
				 *
				 * @type {SDSC.lottery.slotmachine.SlotMachineDataOTO}
				 */
				var slotMachineData = data.slotMachineData;

				var permission = slotMachineData.slotMachineExtraPlayPermissionLevel,
					slotMachineRun = data.slotMachineRun;

				if (BC.EnumMetadata.permissionLevel.constants.ENABLED.name === permission) {
					return slotMachineRun === true ? BC.utils.BehaviorUtils.behaviors.DISABLED : BC.utils.BehaviorUtils.behaviors.ENABLED;

				} else {
					return BC.utils.BehaviorUtils.behaviors[permission];
				}
			}
		},
		slotMachine: {
			bind: '{slotMachinePanel}',
			/**
			 *
			 * @param {SDSC.lottery.slotmachine.SlotMachinePanelOTO} slot machine panel
			 */
			get: function (viewSkin) {
				return viewSkin.slotMachine;
			}
		},
		slotMachineInfoFieldUi: {
			bind: '{slotMachineTheme}',
			get: function (slotMachineTheme) {
				return BC.utils.RecordUtils.idOf(slotMachineTheme) === SDSC.EnumMetadata.competition.SlotMachineTheme.constants.CUPRA.name ? 'field-ui-sm-cupra' : 'field-ui-sm-seat';
			}
		},
		topLineUi: {
			bind: '{slotMachineTheme}',
			get: function (slotMachineTheme) {
				return BC.utils.RecordUtils.idOf(slotMachineTheme) === SDSC.EnumMetadata.competition.SlotMachineTheme.constants.CUPRA.name ? 'top-line-ui-sm-cupra' : 'top-line-ui-sm-seat';
			}
		}

	},

	data: {
		slotMachineControllerUrl: 'slotMachine',

		competitionId: undefined,
		lotterySaleEvaluationGroupId: undefined,
		lotteryPeriodId: undefined,
		salesmanId: undefined,
		slotMachinePanel: undefined,
		slotMachineData: undefined,
		slotMachineRun: false,
		slotMachineSlowing: false,

		slotMachineTheme: null
	}
});