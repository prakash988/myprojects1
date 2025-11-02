/**
 * SlotMachineRestriction SubTabViewModel
 *
 * @author Sreeraj Rajappan
 * @since 10-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.restriction.SlotMachineRestrictionTabViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.sdscSlotMachineRestrictionTabViewModel',

	mixins: ['BC.data.mixin.TContextModelMixin'],

	requires: [
		'BC.ToMetadata',
		'BC.data.GridStore',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'SDSC.EnumMetadata',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionBrowseViewOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionItemOTOModel'
	],

	stores: {
		slotMachineRestrictionGridStore: {
			type: 'bcGridStore',
			url: 'slotMachineConfig/readSlotMachineRestrictionBrowseView.json',
			model: 'SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionItemOTOModel',
			remoteSort: false,
			sorters: [
				{
					property: SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionItemOTOModel.metadata.lastName.name,
					direction: 'ASC'
				}
			],
			listeners: {
				responsedata: 'onGridStoreResponseData'
			},
			proxy: {
				extraParams: {
					competitionId: '{competitionId}'
				},
				reader: {
					totalProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.totalCount.name,
					rootProperty: 'data.' + BC.ToMetadata.datalist.BaseDataListOTO.fields.data.name
				}
			}
		},

		salesmanComboStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'slotMachineConfig/readSlotMachineRestrictionSalesmanList.json'
		},

		restrictionPeriodListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'slotMachineConfig/readAvailableSlotMachineRestrictionPeriodList.json',
			proxy: {
				extraParams: {
					competitionId: '{competitionId}'
				}
			}
		},

		restrictionPrizeCategoryListStore: {
			type: 'bcKeyValueStore',
			tContext: '{tContext}',
			url: 'slotMachineConfig/readAvailableSlotMachineRestrictionPrizeCategoryList.json',
			proxy: {
				extraParams: {
					slotMachinePeriodId: '{slotMachinePeriodId}'
				}
			}
		}
	},

	formulas: {
		restrictionCreationBehavior:
			BC.utils.BehaviorUtils.createBehaviorPermissionFormula(
				SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionBrowseViewOTOModel.metadata.slotMachineRestrictionCreationPermissionLevel.name
			),

		restrictionModificationModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.slotMachineRestrictionModificationPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		restrictionDeleteModeBehavior: BC.utils.BehaviorUtils.createModeBehaviorPermissionFormula(
			SDSC.modelGen.lottery.slotmachine.config.SlotMachineRestrictionDetailOTOModel.metadata.slotMachineRestrictionDeletionPermissionLevel.name,
			null,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN
		),

		restrictionPeriodListModeBehavior: {

			bind: '{restrictionDetailData.restrictionType}',
			/**
			 * @returns {ModeBehavior}
			 */
			get: function (restrictionType) {
				var restrictionTypeId = Ext.isObject(restrictionType) ? restrictionType.id : restrictionType;

				return restrictionTypeId === SDSC.EnumMetadata.competition.LotteryRestrictionType.constants.LOTTERY_PERIOD.name ||
				restrictionTypeId === SDSC.EnumMetadata.competition.LotteryRestrictionType.constants.LOTTERY_PRIZE_CATEGORY.name ?
					BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
			}
		},

		restrictionPrizeCategoryListModeBehavior: function (get) {
			var restrictionType = get('restrictionDetailData.restrictionType'),
				restrictionTypeId = Ext.isObject(restrictionType) ? restrictionType.id : restrictionType,
				slotMachinePeriod = get('restrictionDetailData.slotMachinePeriod');

			return restrictionTypeId === SDSC.EnumMetadata.competition.LotteryRestrictionType.constants.LOTTERY_PRIZE_CATEGORY.name &&
			!Ext.isEmpty(slotMachinePeriod) ?
				BC.utils.BehaviorUtils.modeBehaviors.disabledForViewOnly : BC.utils.BehaviorUtils.modeBehaviors.hiddenForAll
		}
	},

	data: {
		restrictionDialogMode: BC.utils.BehaviorUtils.modes.view,
		restrictionDetailData: null,
		changeTimestamp: null,
		slotMachineRestrictionId: null,
		slotMachinePeriodId: null
	}
});