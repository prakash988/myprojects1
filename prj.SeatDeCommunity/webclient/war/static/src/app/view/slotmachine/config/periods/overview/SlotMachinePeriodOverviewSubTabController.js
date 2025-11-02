/**
 * Slot Machine Period Overview Sub Tab Controller
 *
 * @author Divya Sharma
 * @since 02-11-2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.overview.SlotMachinePeriodOverviewSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachinePeriodOverviewSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTOModel',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewPuzzleDefinitionOTOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			params = { slotMachinePeriodId: vm.get('slotMachinePeriodId') };

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachineOverviewDefinitionData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {

					/**
					 * @type{SDSC.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTO} data
					 */
					var data = result.data;
					if (result.success && data) {
						data.puzzleDefinition1Flag = Ext.isObject(data.puzzleDefinition1) && !Ext.isEmpty(data.puzzleDefinition1.activeImage.id);
						data.puzzleDefinition2Flag = Ext.isObject(data.puzzleDefinition2) && !Ext.isEmpty(data.puzzleDefinition2.activeImage.id);
						data.puzzleDefinition3Flag = Ext.isObject(data.puzzleDefinition3) && !Ext.isEmpty(data.puzzleDefinition3.activeImage.id);
						data.puzzleDefinition4Flag = Ext.isObject(data.puzzleDefinition4) && !Ext.isEmpty(data.puzzleDefinition4.activeImage.id);
						data.puzzleDefinition5Flag = Ext.isObject(data.puzzleDefinition5) && !Ext.isEmpty(data.puzzleDefinition5.activeImage.id);
						data.puzzleDefinition6Flag = Ext.isObject(data.puzzleDefinition6) && !Ext.isEmpty(data.puzzleDefinition6.activeImage.id);
						vm.set('overviewDefinitionData', data);
					}
				}
			);
		v.setLoading(false);
	},

	onCancel: function () {
		var vm = this.getViewModel(),
			periodOverviewMode = vm.get('periodOverviewMode');
		if (periodOverviewMode === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isPeriodTabHidden', true);
		}
		vm.set('periodOverviewMode', BC.utils.BehaviorUtils.modes.view);
		vm.set('overviewDefinitionData', null);
	},

	onEdit: function () {
		var vm = this.getViewModel();
		vm.set('periodOverviewMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onSave: function () {
		if (!this.getView().child('form').isValid()) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = me.createOverviewDefinitionDataITO();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachineOverviewDefinitionData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('periodOverviewMode', BC.utils.BehaviorUtils.modes.view);
				}
				v.setLoading(false);
			})
			.done();
	},

	onPuzzleActiveChange: function (checkbox, newValue) {
		var vm = this.getViewModel();
		newValue
			? vm.set('isSectionHidden', false)
			: vm.set('isSectionHidden', true);

		if (checkbox.hasFocus && !newValue) {
			var overviewDefinitionData = vm.get('overviewDefinitionData');
			overviewDefinitionData.puzzleDefinition1Flag = false;
			overviewDefinitionData.puzzleDefinition2Flag = false;
			overviewDefinitionData.puzzleDefinition3Flag = false;
			overviewDefinitionData.puzzleDefinition4Flag = false;
			overviewDefinitionData.puzzleDefinition5Flag = false;
			overviewDefinitionData.puzzleDefinition6Flag = false;
		}
	},

	onPuzzleDefinitionFlagChange: function (checkBox, value) {
		if (checkBox.hasFocus && value === false) {
			var fieldset = checkBox.up('fieldset');
			for (var i = 0; i < fieldset.items.length; i++) {
				if (Ext.isXType('sdscSlotMachineConfigImage')) {
					fieldset.items[i].getValue().id = null;
					fieldset.items[i].getValue().text = null;
				}
				else {
					fieldset.items[i].setValue(null);
				}
			}
		}
	},

	/**
	 *
	 * @param {Ext.form.FieldSet} fieldset
	 */
	onPuzzleDefinitionCollapse: function (fieldset) {
		var items = fieldset.query('sdscSlotMachineConfigImage'),
			titleField = fieldset.query('bcTextField');

		if (titleField[0]){
			titleField[0].setValue('');
		}

		for (var j = 0; j < items.length; j++) {
			items[j].getFileField().reset();

			if (items[j].getValue()) {
				items[j].getValue().id = null;
				items[j].getValue().text = '';
				items[j].toggleToView(false, true);
			}
		}
	},

	onPuzzleDefinitionExpand: function (fieldset) {

		var vm = this.getViewModel(),
			items = fieldset.query('sdscSlotMachineConfigImage'),
			puzzleDefinitionOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachineOverviewPuzzleDefinitionOTOModel.metadata,
			imageFieldKeyValueOTO = SDSC.modelGen.lottery.slotmachine.config.SlotMachineImageFieldKeyValueOTOModel.metadata;
		for (var j = 0; j < items.length; j++) {

			if (Ext.isEmpty(items[j].getValue())) {
				items[j].setValue({
					fieldDescription: vm.get('overviewDefinitionData.puzzleDefinition' + j + '.' + puzzleDefinitionOTO.activeImage.name + '.' + imageFieldKeyValueOTO.fieldDescription.name),
					fieldType: vm.get('overviewDefinitionData.puzzleDefinition' + j + '.' + puzzleDefinitionOTO.activeImage.name + '.' + imageFieldKeyValueOTO.fieldType.name),
					id: null,
					imageInfo: null,
					text: null
				});
			}
		}
	},

	createOverviewDefinitionDataITO: function () {
		var me = this,
			vm = me.getViewModel(),

			/**
			 *
			 * @type { SDSC.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataOTO} overviewDefinitionData
			 */
			overviewDefinitionData = vm.get('overviewDefinitionData'),
			/**
			 * @type {SDSC.lottery.slotmachine.config.SlotMachineOverviewDefinitionDataITO} params
			 */
			params = {};

		params.changeTimestamp = overviewDefinitionData.changeTimestamp;
		params.puzzleActive = overviewDefinitionData.puzzleActive;
		params.title = overviewDefinitionData.title;
		params.slotMachinePeriodId = overviewDefinitionData.slotMachinePeriodId;
		params.backgroundImageId = overviewDefinitionData.backgroundImage.id;

		params.puzzleDefinition1 = me.createOverviewPuzzleDefinitionITO(1);
		params.puzzleDefinition2 = me.createOverviewPuzzleDefinitionITO(2);
		params.puzzleDefinition3 = me.createOverviewPuzzleDefinitionITO(3);
		params.puzzleDefinition4 = me.createOverviewPuzzleDefinitionITO(4);
		params.puzzleDefinition5 = me.createOverviewPuzzleDefinitionITO(5);
		params.puzzleDefinition6 = me.createOverviewPuzzleDefinitionITO(6);

		return params;
	},

	createOverviewPuzzleDefinitionITO: function (index) {
		var me = this,
			vm = me.getViewModel(),
			/** @type {SDSC.lottery.slotmachine.config.SlotMachineOverviewPuzzleDefinitionOTO} puzzleDefinition */
			puzzleDefinition = vm.get('overviewDefinitionData.puzzleDefinition' + index),
			/** @type {SDSC.lottery.slotmachine.config.SlotMachineOverviewPuzzleDefinitionITO} params */
			params = {};

		if (!vm.get('overviewDefinitionData.puzzleActive')){
			return null;
		}

		if (Ext.isEmpty(puzzleDefinition.activeImage.id)) {
			puzzleDefinition = null;
		}

		if (Ext.isObject(puzzleDefinition)) {
			params.defaultImageId = Ext.isObject(puzzleDefinition.defaultImage) ? puzzleDefinition.defaultImage.id : null;
			params.activeImageId = Ext.isObject(puzzleDefinition.activeImage) ? puzzleDefinition.activeImage.id : null;
			params.title = puzzleDefinition.title;
			params.activeSince = puzzleDefinition.activeSince;

			return params;
		}
		else {
			return null;
		}
	},

	onPuzzleDefinitionFlagCheck: function (index) {
		var vm = this.getViewModel(),
			overviewDefinitionData = vm.get('overviewDefinitionData'),
			puzzleDefinitionFlag = vm.get('overviewDefinitionData.puzzleDefinition' + index + 'Flag');

		if (!puzzleDefinitionFlag) {
			vm.set(vm.get('overviewDefinitionData.puzzleDefinition' + index), {});
		}
	}
});