/**
 * Slot Machine Prize Category Settings Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 31-10-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.prize.settings.SlotMachinePrizeCategorySettingsSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePrizeCategorySettingsSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataITOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			selectedSettingsRecord = vm.get('selectedSettingsRecord'),
			slotMachinePrizeCategoryId = Ext.isObject(selectedSettingsRecord) ? selectedSettingsRecord.id : vm.get('slotMachinePrizeCategoryId');
		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachinePrizeCategorySettingsData.json',
				params: BC.utils.RequestUtils.encodeRequestParams({
					slotMachinePrizeCategoryId: slotMachinePrizeCategoryId
				}),
				tContext: vm.get('tContext')
			})
			.then(function (result) {

				/**
				 * @type{SDSC.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataOTO} data
				 */
				var data = result.data;
				if (result.success && data) {
					vm.set('prizeCategorySettingsData', data);
				}
				v.setLoading(false);
			})
			.done();

	},

	onSave: function () {

		if (!this.getView().child('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			itoMetadata = SDSC.modelGen.lottery.slotmachine.config.SlotMachinePrizeCategorySettingsDataITOModel.metadata,
			prizeCategorySettingsData = vm.get('prizeCategorySettingsData'),
			params;

		prizeCategorySettingsData.prizeCategoryImageId = Ext.isObject(prizeCategorySettingsData.prizeCategoryImage)
			? prizeCategorySettingsData.prizeCategoryImage.id
			: null;
		prizeCategorySettingsData.wonPrizeCategoryImageId = Ext.isObject(prizeCategorySettingsData.wonPrizeCategoryImage)
			? prizeCategorySettingsData.wonPrizeCategoryImage.id
			: null;
		prizeCategorySettingsData.prizeImageId = Ext.isObject(prizeCategorySettingsData.prizeImage)
			? prizeCategorySettingsData.prizeImage.id
			: null;

		v.setLoading();

		params = BC.utils.RecordUtils.getByTOMetadata(prizeCategorySettingsData, itoMetadata);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachinePrizeCategorySettingsData.json',
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('prizeCategorySettingsMode', BC.utils.BehaviorUtils.modes.view);
				}
				v.setLoading(false);
			})
			.done();
	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('prizeCategorySettingsMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			prizeCategorySettingsMode = vm.get('prizeCategoryBaseDataMode');
		if (prizeCategorySettingsMode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isPrizeCategoryTabHidden', true);
		}
		vm.set('prizeCategorySettingsMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('prizeCategorySettingsData', null);
	}
});