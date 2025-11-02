/**
 * SlotMachine PrizeOverview SubTabController
 *
 * @author Sreeraj Rajappan
 * @since 14-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prizeOverview.SlotMachinePrizeOverviewSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePrizeOverviewSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			params = {
				slotMachinePeriodId: vm.get('slotMachinePeriodId')
			};
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachinePrizeOverviewDefinitionData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					v.setLoading(false);
					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						vm.set('prizeOverviewData', data);
					}
				}
			);
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			prizeOverviewMode = vm.get('prizeOverviewMode');
		if (prizeOverviewMode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isPeriodTabHidden', true);
		}
		vm.set('prizeOverviewMode', BC.utils.BehaviorUtils.modes.view);
	},

	onEdit: function () {
		this.getViewModel().set('prizeOverviewMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params,
			/**
			 * @type {SDSC.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTO} prizeOverviewData
			 */
			prizeOverviewData = vm.get('prizeOverviewData');

		if (Ext.isEmpty(prizeOverviewData.currentPrizeOverviewBackgroundImage.id)) {   //Checking validation

			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}
		else if (prizeOverviewData.wonPrizeOverviewActive && !prizeOverviewData.wonPrizeOverviewBackgroundImage.id) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		v.setLoading(true);

		params = me.createPrizeOverviewDefinitionDataITO();

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachinePrizeOverviewDefinitionData.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('prizeOverviewMode', BC.utils.BehaviorUtils.modes.view);
				}
				v.setLoading(false);
			})
			.done();
	},

	createPrizeOverviewDefinitionDataITO: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 *
			 * @type { SDSC.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTO} prizeOverviewData
			 */
			prizeOverviewData = vm.get('prizeOverviewData'),
			/**
			 * @type {SDSC.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataITO} params
			 */
			params = {};
		params.currentPrizeOverviewBackgroundImageId = Ext.isObject(prizeOverviewData.currentPrizeOverviewBackgroundImage) ? prizeOverviewData.currentPrizeOverviewBackgroundImage.id : null;
		params.wonPrizeOverviewBackgroundImageId = Ext.isObject(prizeOverviewData.wonPrizeOverviewBackgroundImage) ? prizeOverviewData.wonPrizeOverviewBackgroundImage.id : null;
		params.wonPrizeOverviewActive = prizeOverviewData.wonPrizeOverviewActive;
		params.changeTimestamp = prizeOverviewData.changeTimestamp;
		params.slotMachinePeriodId = prizeOverviewData.slotMachinePeriodId;

		return params;
	},

	onFieldSetExpand: function () {
		var vm = this.getViewModel(),
			prizeOverviewDefinitionDataOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel.metadata;

		vm.set('prizeOverviewData.' + prizeOverviewDefinitionDataOTO.wonPrizeOverviewActive.name, true);
	},

	onFieldSetCollapse: function (fs) {
		var vm = this.getViewModel(),
			prizeOverviewDefinitionDataOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeOverviewDefinitionDataOTOModel.metadata,
			wonPrizeOverviewBackgroundImageDescriptor = 'prizeOverviewData.' + prizeOverviewDefinitionDataOTO.wonPrizeOverviewBackgroundImage.name,
			wonPrizeOverviewBackgroundImageValue = vm.get(wonPrizeOverviewBackgroundImageDescriptor);

		vm.set('prizeOverviewData.' + prizeOverviewDefinitionDataOTO.wonPrizeOverviewActive.name, false);

		if (Ext.isObject(wonPrizeOverviewBackgroundImageValue)) {
			wonPrizeOverviewBackgroundImageValue.id = null;
			wonPrizeOverviewBackgroundImageValue.text = null;

			vm.set(wonPrizeOverviewBackgroundImageDescriptor, wonPrizeOverviewBackgroundImageValue);
		}
	}
});