/**
 * Slot Machine Period Overview Sub Tab ViewModel
 *
 * @author Divya Sharma
 * @since 02-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.overview.SlotMachinePeriodOverviewSubTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachinePeriodOverviewSubTabViewModel',
	mixins: ['BC.data.mixin.TContextModelMixin'],
	requires: [
		'BC.utils.BehaviorUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel'
	],

	formulas: {
		periodOverviewModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'overviewDefinitionData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel.metadata.slotMachineOverviewDefinitionDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.enabledForViewOnly
			),

		puzzleActiveModificationModeBehavior:
			BC.utils.BehaviorUtils.createModeBehaviorRestrictedPermissionFormula(
				'overviewDefinitionData.' + SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTOModel.metadata.slotMachineOverviewDefinitionDataModificationPermissionLevel.name,
				BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly
			),

		puzzleDefinition1ItemsDisabled: {
			get: function (get) {
				var periodOverviewMode = get('periodOverviewMode'),
					puzzleDefinition1Flag = get('overviewDefinitionData.puzzleDefinition1Flag');
				if (periodOverviewMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				else {
					return !puzzleDefinition1Flag;
				}
			}
		},

		puzzleDefinition2ItemsDisabled: {
			get: function (get) {
				var periodOverviewMode = get('periodOverviewMode'),
					puzzleDefinition2Flag = get('overviewDefinitionData.puzzleDefinition2Flag');
				if (periodOverviewMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				else {
					return !puzzleDefinition2Flag;
				}
			}
		},

		puzzleDefinition3ItemsDisabled: {
			get: function (get) {
				var periodOverviewMode = get('periodOverviewMode'),
					puzzleDefinition3Flag = get('overviewDefinitionData.puzzleDefinition3Flag');
				if (periodOverviewMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				else {
					return !puzzleDefinition3Flag;
				}
			}
		},

		puzzleDefinition4ItemsDisabled: {
			get: function (get) {
				var periodOverviewMode = get('periodOverviewMode'),
					puzzleDefinition4Flag = get('overviewDefinitionData.puzzleDefinition4Flag');
				if (periodOverviewMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				else {
					return !puzzleDefinition4Flag;
				}
			}
		},

		puzzleDefinition5ItemsDisabled: {
			get: function (get) {
				var periodOverviewMode = get('periodOverviewMode'),
					puzzleDefinition5Flag = get('overviewDefinitionData.puzzleDefinition5Flag');
				if (periodOverviewMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				else {
					return !puzzleDefinition5Flag;
				}
			}
		},

		puzzleDefinition6ItemsDisabled: {
			get: function (get) {
				var periodOverviewMode = get('periodOverviewMode'),
					puzzleDefinition6Flag = get('overviewDefinitionData.puzzleDefinition6Flag');
				if (periodOverviewMode === BC.utils.BehaviorUtils.modes.view) {
					return true;
				}
				else {
					return !puzzleDefinition6Flag;
				}
			}
		}
	},

	data: {
		periodOverviewMode: BC.utils.BehaviorUtils.modes.view,
		overviewDefinitionData: null,
		isSectionHidden: true
	}
});