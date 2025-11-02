/**
 * Customer RrdiNumberRelation DetailDialog Controller
 *
 * @author petr.darbujan
 * @since 31.10.2020
 */
Ext.define('PSAFS.view.customer.rrdi.dialog.CustomerRrdiNumberRelationDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerRrdiNumberRelationDetailDialogController',

	requires: [
		'BC.EnumMetadata',
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	uses: [
		'PSAFS.modelGen.customer.CustomerDetailOTOModel'
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = 'customer/readCustomerRrdiNumberRelationDetail.json',
			params = { customerRrdiNumberId: vm.get('customerRrdiNumberId') };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				/** @type{PSAFS.customer.CustomerRrdiNumberRelationDetailOTO} */
				const data = result.data;

				if (result.success && data) {
					Ext.suspendLayouts();
					vm.set('relationDetail', data);
					Ext.resumeLayouts(true);
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onBrandSelect: function (combo, record) {
		const vm = this.getViewModel();
		if (combo.hasFocus === true) {
			vm.set('brandFocus', true)
		} else {
			vm.set('brandFocus', false)
		}

		this.getViewModel().set('mandantId', (record) ? record.getId() : null);
	},

	onNewRelation: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			url = 'customer/readCustomerRrdiNumberRelationDetailForNewRelation.json',
			params = {
				customerId: vm.get('customerId'),
				mandantId: vm.get('mandantId'),
				rrdiNumber: vm.get('rrdiNumber')
			};

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				const data = result.data;

				if (result.success === true && data) {
					vm.set('relationDetail', data);
					vm.set('message', data.message);
					vm.set('viewLinkedCustomerPermissionLevel', data.viewLinkedCustomerPermissionLevel)
					v.lookupReference('rrdiNumberCombobox').validate();
				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 * @param {Ext.form.field.ComboBox} combo
	 * @param {Ext.data.Model} record
	 */
	onRrdiMemberSelect: function (combo, record) {
		const vm = this.getViewModel();
		if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create) {
			this.getViewModel().set('rrdiNumber', (record) ? record.getId() : null);
			this.onNewRelation();
		}
	},

	onOpenExistingRelation: function () {
		PSAFS.MainTabPanel.openCustomerDetailTab(
			this.getViewModel().get('relationDetail.linkedCustomerId'),
			PSAFS.modelGen.customer.CustomerDetailOTOModel.metadata.viewCustomerRrdiNumberRelationListPermissionLevel.name);
	},

	onRrdiNumberRelationCreate: function () {
		const me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.customer.rrdi.prompt.CREATE_RELATION,
			function (choice) {
				if (choice === 'yes') {
					me.onCreate();
				}
			}
		);
	},

	onCreate: function () {
		if (!this.getView().getForm().isValid()) {
			return
		}

		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = this.createNewCustomerRrdiNumberRelationITO();

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/createCustomerRrdiNumberRelation.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				const data = result.data;
				if (result.success === true && data) {
					Ext.suspendLayouts();
					vm.set('mandantId', null);
					vm.set('selectedRrdiMember', null);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.view);
					vm.set('customerRrdiNumberId', data.id);
					v.fireEvent('datachanged');
					me.onClose();
					Ext.resumeLayouts(true);

				}

			}).always(v.setLoading.bind(v, false))
			.done();
	},

	onRrdiNumberRelationDeactivate: function () {
		const me = this;
		BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, PSAFS.i18n.text.DO_YOU_REALLY_WANT_TO_DEACTIVATE_THE_RELATION_,
			function (choice) {
				if (choice === 'yes') {
					me.onDeactivate();
				}
			}
		);
	},

	onDeactivate: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerRrdiNumberId: vm.get('customerRrdiNumberId'),
				changeTimestamp: vm.get('relationDetail.changeTimestamp')
			}

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: 'customer/deactivateCustomerRrdiNumberRelation.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
			})
			.then(function (result) {
				const data = result.data;
				v.fireEvent('datachanged');
				me.onClose();
			}).always(v.setLoading.bind(v, false))
			.done();
	},

	/**
	 *
	 * @returns {PSAFS.customer.NewCustomerRrdiNumberRelationITO}
	 */
	createNewCustomerRrdiNumberRelationITO: function () {
		const vm = this.getViewModel();

		return {
			customerId: vm.get('customerId'),
			mandantId: vm.get('mandantId'),
			rrdiNumber: vm.get('selectedRrdiMember.id')
		}
	},

	onClose: function () {
		const vm = this.getViewModel(),
			v = this.getView();

		vm.set('mandantId', null);
		vm.set('selectedRrdiMember', null);
		vm.set('relationDetail', null);
		vm.set('viewLinkedCustomerPermissionLevel', BC.EnumMetadata.permissionLevel.constants.HIDDEN.name);

		v.getForm().reset();
		v.hide();
	},

	/**
	 *
	 * @param {PSAFS.system.MandantKeyValueOTO} value
	 * @returns {string}
	 */
	mandantRenderer: function (value) {
		if (Ext.isObject(value)) {
			/** @type{PSAFS.customer.CustomerRrdiNumberRelationDetailOTO} */
			const relationDetail = this.getViewModel().get('relationDetail');
			return (relationDetail.rrdiNumberShared)
				? '<em>' + value.text + '</em>'
				: value.text;
		} else {
			return '';
		}
	}

});
