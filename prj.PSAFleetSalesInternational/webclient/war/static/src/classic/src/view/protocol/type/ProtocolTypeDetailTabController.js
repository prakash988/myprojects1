/**
 * Controller for ProtocolTypeDetailTab
 *
 * @author bretislav.kindl
 * @since 18.09.2020
 */
Ext.define('PSAFS.view.protocol.type.ProtocolTypeDetailTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsProtocolTypeDetailTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.CommonUtils',
		'BC.utils.RecordUtils',
		'BC.utils.RequestUtils',
		'PSAFS.i18n',
		'PSAFS.modelGen.protocol.type.ChangedProtocolTypeITOModel',
		'PSAFS.modelGen.protocol.type.NewProtocolTypeITOModel',
		'PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel'
	],

	createNew: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel();
		vm.set('subTabMode', BC.utils.BehaviorUtils.modes.create);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolType/readProtocolTypeDetailForNew.json',
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.type.ProtocolTypeDetailOTO} data
				 */
				const data = result.data;

				BC.utils.CommonUtils.doWithSuspendedLayouts(function () {

					if (result.success && data) {
						vm.set('protocolDataRecord', data);
						me.setPermissions();
						vm.set('salesTypeDisabled', true);
						vm.set('mandantDisabled', true);
						vm.notify();
					}
				});

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	setPermissions: function () {
		const me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.protocol.type.ProtocolTypeDetailOTO} data
			 */
			params = vm.get('protocolDataRecord');
		vm.set('protocolDeletePermission', BC.utils.BehaviorUtils.createModeBehavior(
			params.protocolTypeDeletionPermissionLevel,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN));
		vm.set('protocolModificationPermission', BC.utils.BehaviorUtils.createModeBehavior(
			params.protocolTypeModificationPermissionLevel,
			BC.utils.BehaviorUtils.behaviors.HIDDEN,
			BC.utils.BehaviorUtils.behaviors.HIDDEN));
		vm.set('fieldsHidden', params.protocolBehaviorFieldsPermissionLevel === BC.utils.BehaviorUtils.behaviors.HIDDEN.name);
	},

	cancelCreateMode: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
		me.onRefresh();
	},

	onRender: function () {
		const me = this,
			vm = me.getViewModel();

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create) {
			me.createNew();
		} else {
			me.onRefresh();
		}
	},

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			protocolTypeId = vm.get('protocolTypeId');

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolType/readProtocolTypeDetail.json',
				params: {
					protocolTypeId: protocolTypeId
				},
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				/**
				 * @type {PSAFS.protocol.type.ProtocolTypeDetailOTO} data
				 */
				const data = result.data;

				if (result.success && data) {
					BC.utils.CommonUtils.doWithSuspendedLayouts(function () {
						vm.set('protocolDataRecord', data);
						me.setPermissions();
					});
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	changeMarket: function (field) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
			vm.set('selectedBrand', null);
			if (field.validate()) {
				vm.set('mandantDisabled', false);
			} else {
				vm.set('mandantDisabled', true);
			}
		}
	},

	changeProtocolLevel: function (field) {
		const me = this,
			vm = me.getViewModel();
		if (vm.get('subTabMode') !== BC.utils.BehaviorUtils.modes.view) {
			vm.set('selectedSalesType', null);
			if (field.validate()) {
				vm.set('salesTypeDisabled', false);
			} else {
				vm.set('salesTypeDisabled', true);
			}
		}
	},

	onDelete: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			changeTimestamp = vm.get('protocolDataRecord').changeTimestamp,
			protocolTypeId = vm.get('protocolTypeId');

		Ext.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.DELETECUSTOMER_DO_YOU_REALLY_WANT_TO_DELETE_THE_PROTOCOL__, function (button) {
			if (button === 'yes') {

				v.setLoading(true);

				BC.utils.RequestUtils
					.ajax({
						url: 'protocolType/deleteProtocolType.json',
						params: {
							protocolTypeId: protocolTypeId,
							changeTimestamp: changeTimestamp
						},
						tContext: vm.get('tContext')
					})
					.then(function (result) {
						if (result.success) {
							v.destroy();
						}
					}).always(v.setLoading.bind(v, false))
					.done();
			}
		}, this);

	},

	onEdit: function () {
		const me = this,
			vm = me.getViewModel();
		vm.set('subTabMode', BC.utils.BehaviorUtils.modes.edit);
	},

	onEditCancel: function () {
		const me = this;

		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
			function (choice) {
				if (choice === 'yes') {
					me.doEditCancel();
				}
			});
	},

	doEditCancel: function () {
		const vm = this.getViewModel();

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create) {
			this.onClose();
			return;
		}

		vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
		this.onRefresh();
	},

	onSave: function (btn) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.protocol.type.ProtocolTypeDetailOTO} data
			 */
			params = vm.get('protocolDataRecord'),
			form = btn.up('psafsProtocolTypeDetailTab').getComponent('protocolTypeDetailForm');

		//validation
		form.validate();
		if (!form.isValid()) {
			return;
		}

		if (vm.get('subTabMode') === BC.utils.BehaviorUtils.modes.create) {
			me.onCreateNew();
			return;
		}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolType/updateProtocolType.json',
				params: BC.utils.RecordUtils.getByTOMetadata(params, PSAFS.modelGen.protocol.type.ChangedProtocolTypeITOModel.metadata),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					v.fireEvent('datachanged');
					me.onRefresh();
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onStandardProtocolCarModelSetTypeChange: function (btn, newValue) {
		const me = this,
			vm = me.getViewModel(),
			metadata = PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata;

		if (newValue) {
			const strategy = vm.get('protocolDataRecord.' + metadata.protocolCreationStrategy.name);
			if (!strategy) {
				vm.set('protocolDataRecord.' + metadata.protocolCreationStrategy.name, PSAFS.EnumMetadata.protocol.ProtocolCreationStrategy.constants.CAR_MODELS_ON_REQUEST.name);
			}
		}
	},

	onProtocolCarModelSetTypeChange: function (btn, newValue) {
		const form = btn.up('psafsProtocolTypeDetailTab').getComponent('protocolTypeDetailForm'),
			checkboxGroup = btn.up('fieldset').getComponent('checkboxGroupContainer');
		checkboxGroup.setAllowBlank(!newValue);
		checkboxGroup.validate();
	}
	,

	onCreateNew: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = BC.utils.RecordUtils.getByTOMetadata(vm.get('protocolDataRecord'), PSAFS.modelGen.protocol.type.NewProtocolTypeITOModel.metadata, true);

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'protocolType/createProtocolType.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success) {
					vm.set('protocolTypeId', result.data.id);
					vm.set('subTabMode', BC.utils.BehaviorUtils.modes.view);
					v.fireEvent('datachanged');
					me.onRefresh();

				}
			}).always(v.setLoading.bind(v, false))
			.done();
	},
	onChangeCarModelSetType: function(c, newVal) {

		const vm = this.getViewModel();

		switch(newVal.id) {
			case PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.STANDARD.name:
				vm.set('protocolDataRecord.' + PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.importedCarModelSupported.name, false);
				vm.set('protocolDataRecord.' + PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.customCarModelSupported.name, false);
				break;

			case PSAFS.EnumMetadata.protocol.ProtocolCarModelSetType.constants.CUSTOM.name:
				vm.set('protocolDataRecord.' + PSAFS.modelGen.protocol.type.ProtocolTypeDetailOTOModel.metadata.protocolCreationStrategy.name, null);
				break;
		}
	}
})
