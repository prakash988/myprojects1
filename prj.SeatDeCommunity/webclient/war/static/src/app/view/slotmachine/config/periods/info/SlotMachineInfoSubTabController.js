/**
 * Slot machine info sub tab controller
 *
 * @author adam.dressler
 * @since 02.11.2017
 */
Ext.define('SDSC.view.slotmachine.config.periods.info.SlotMachineInfoSubTabController', {
	extend: 'BC.view.panel.SlaveTabController',
	alias: 'controller.sdscSlotMachineInfoSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataITOModel'
	],

	onRefresh: function () {
		var vm = this.getViewModel(),
			v = this.getView(),
			params = { competitionId: vm.get('slotMachinePeriodId') };

		v.setLoading(true);
		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/readSlotMachineInfoData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(
				function (result) {
					if (result.success && result.data) {
						vm.set('infoData', result.data);
						v.setLoading(false);
					}
				}
			)
			.done();

	},

	getParams: function () {
		var vm = this.getViewModel(),
			itoMetadata = SDSC.modelGen.lottery.slotmachine.config.SlotMachineInfoLayoutDefinitionDataITOModel.metadata,
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('infoData'), itoMetadata),
			data = vm.get('infoData');

		params.winningSlotMachineImageId = data.winningSlotMachineImage.id;
		params.extraStartButtonDisabledImageId = data.extraStartButtonDisabledImage.id;
		params.extraStartButtonEnabledImageId = data.extraStartButtonEnabledImage.id;
		params.extraStartButtonPressedImageId = data.extraStartButtonPressedImage.id;
		params.startButtonEnabledImageId = data.startButtonEnabledImage.id;
		params.startButtonPressedImageId = data.startButtonPressedImage.id;
		params.startButtonDisabledImageId = data.startButtonDisabledImage.id;
		params.stopButtonDisabledImageId = data.stopButtonDisabledImage.id;
		params.stopButtonEnabledImageId = data.stopButtonEnabledImage.id;
		params.stopButtonPressedImageId = data.stopButtonPressedImage.id;

		return params
	},

	validateButtonsGroups: function (field, newValue) {
		var me = this,
			styleInvalid = 'border: solid #cf4c35 1px',
			styleValid = 'border: solid #d0d0d0 1px',
			getButtonGrup = function (type) {
				return {
					d: { // disabled button
						field: me.lookupReference(type + 'ButtonDisabledImage'),
						isValid: !Ext.isEmpty(me.lookupReference(type + 'ButtonDisabledImage').getFileField().getValue()) || !Ext.isEmpty(me.lookupReference(type + 'ButtonDisabledImage').getValue().text)
					},
					e: { // enabled button
						field: me.lookupReference(type + 'ButtonEnabledImage'),
						isValid: !Ext.isEmpty(me.lookupReference(type + 'ButtonEnabledImage').getFileField().getValue()) || !Ext.isEmpty(me.lookupReference(type + 'ButtonEnabledImage').getValue().text)
					},
					a: { // active button
						field: me.lookupReference(type + 'ButtonPressedImage'),
						isValid: !Ext.isEmpty(me.lookupReference(type + 'ButtonPressedImage').getFileField().getValue()) || !Ext.isEmpty(me.lookupReference(type + 'ButtonPressedImage').getValue().text)
					}
				}
			};

		var buttonGroups = {
			start: getButtonGrup('start'),
			stop: getButtonGrup('stop'),
			extraStart: getButtonGrup('extraStart')
		};

		var fixField = field && field.up ? this.lookupReference(field.up().reference) : null;
		if (fixField) {
			var groupName = fixField.initialConfig.metadata.name.indexOf('start') !== -1 ? 'start' : null;
			groupName = fixField.initialConfig.metadata.name.indexOf('stop') !== -1 ? 'stop' : groupName;
			groupName = fixField.initialConfig.metadata.name.indexOf('extraStart') !== -1 ? 'extraStart' : groupName;

			var buttonType = fixField.initialConfig.metadata.name.toLowerCase().indexOf('disable') !== -1 ? 'd' : null;
			buttonType = fixField.initialConfig.metadata.name.toLowerCase().indexOf('pressed') !== -1 ? 'a' : buttonType;
			buttonType = fixField.initialConfig.metadata.name.toLowerCase().indexOf('enabled') !== -1 ? 'e' : buttonType;

			newValue = field.xtype === 'button' ? '' : newValue;

			if (groupName && buttonType){
				buttonGroups[groupName][buttonType].isValid = !!newValue;
			}
		}

		for (var group in buttonGroups) {
			group = buttonGroups[group];
			group.isValid = (group.d.isValid && group.a.isValid && group.e.isValid) || (!group.d.isValid && !group.a.isValid && !group.e.isValid);
			group.d.field.getFileField().setFieldStyle(group.d.isValid || group.isValid ? styleValid : styleInvalid);
			group.e.field.getFileField().setFieldStyle(group.e.isValid || group.isValid ? styleValid : styleInvalid);
			group.a.field.getFileField().setFieldStyle(group.a.isValid || group.isValid ? styleValid : styleInvalid);
		}

		// actual validation result
		this.isLayoutInvalid = buttonGroups.start.isValid && buttonGroups.stop.isValid && buttonGroups.extraStart.isValid;
		return true // always return true otherwise images will not be uploaded!!!
	},

	onSave: function () {
		var vm = this.getViewModel();

		this.validateButtonsGroups(); // recalculate this.isLayoutInvalid

		if (!this.isLayoutInvalid) {
			BC.utils.MessageUtils.showFormIsInvalid();
			return;
		}

		var me = this,
			v = me.getView(),
			params = { SlotMachinePanelLayoutDefinition: this.getParams() };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'slotMachineConfig/modifySlotMachinePanelInfoData.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (!Ext.isDefined(result.success)) {
					vm.set('infoMode', BC.utils.BehaviorUtils.modes.view);
				}

				if (result.success) {
					this.isLayouValidalid = false;
					vm.set('infoMode', BC.utils.BehaviorUtils.modes.view);
					v.setLoading(false);
				}
			})
			.done();
	},

	onCancel: function () {
		this.getViewModel().set('infoMode', BC.utils.BehaviorUtils.modes.view);
		this.getViewModel().set('infoData',null);
	},

	onEdit: function () {
		this.getViewModel().set('infoMode', BC.utils.BehaviorUtils.modes.edit);
	}
});