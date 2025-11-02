/**
 * CustomerPersonDetailDialogController
 *
 * @author Sreeraj Rajappan
 * @since 29-01-2018
 */
Ext.define('PSAFS.view.common.partner.CustomerPersonDetailDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsCustomerPersonDetailDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactParticipantOTOModel',
		'PSAFS.modelGen.customer.CustomerPersonDetailOTOModel'
	],

	onLoadDialog: function (customerPersonId, mode, parentMode) {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			url = mode === BC.utils.BehaviorUtils.modes.create ?
				'customer/readCustomerPersonForTemplate.json' : 'customer/readCustomerPersonDetail.json',
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL,
			params = {};

		vm.set('dialogMode', mode);
		dlg.setMode(mode);
		vm.set('customerPersonId', customerPersonId);

		if (parentMode) {
			vm.set('parentMode', parentMode);
		}

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params.customerId = vm.get('customerId');
		} else {
			params.customerPersonId = customerPersonId;
		}

		if(vm.get('newSecretaryMode')){
			params.isCustomerPersonSecretary = true;
		}

		dlg.setTitle(PSAFS.i18n.text.common.title.CONTACTPERSON + " - " + modeLabel);
		dlg.show();
		dlg.getForm().reset();
		dlg.down('bcSlaveTabPanel').setActiveTab(dlg.down('psafsCustomerPersonOtherPersonalDataSubTab'));
		dlg.setLoading(true);
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				/** @type{PSAFS.customer.CustomerPersonDetailOTO} */
				var data = result.data;

				if (result.success && data) {
					vm.set('dialogRecord', data);
					vm.getStore('emailSupportTypeStore').loadRawData(data.availableEmailSupportTypeList);
					vm.set('isCustomerPersonReferenced', data.isCustomerPersonReferenced);
					vm.set('stopModeBehavior', BC.utils.BehaviorUtils.modeBehaviors.readOnlyForViewOnly);
					vm.set('secretaryComboSelection', data.secretaryCustomerPerson);

					var customerPersonDetailOTO = PSAFS.modelGen.customer.CustomerPersonDetailOTOModel.metadata;
					vm.set(customerPersonDetailOTO.customerPersonDeletionPermissionLevel.name, data.customerPersonDeletionPermissionLevel);
					vm.set(customerPersonDetailOTO.customerPersonModificationPermissionLevel.name, data.customerPersonModificationPermissionLevel);
					vm.set(customerPersonDetailOTO.customerPersonCreationPermissionLevel.name, data.customerPersonCreationPermissionLevel);
					vm.set(customerPersonDetailOTO.secretaryCustomerPersonModificationPermissionLevel.name, data.secretaryCustomerPersonModificationPermissionLevel);
					vm.set(customerPersonDetailOTO.isActiveModificationPermissionLevel.name, data.isActiveModificationPermissionLevel);
				}

				vm.notify();
				dlg.getForm().validate();
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	newSecretaryCreationDialog: function () {
		let me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			newDlg = v.getSecretaryContactDialog(),
			newVM = newDlg.getViewModel(),
			newCont = newDlg.getController(),
			parentDialogId = v.getId();
		newVM.set('customerId',vm.get('customerId'));
		newVM.set('newSecretaryMode',true);
		newVM.set('parentDialogId',parentDialogId);
		v.setLoading(true);
		newCont.onLoadDialog(vm.get('customerId'), BC.utils.BehaviorUtils.modes.create);
		newCont.onCustomerPersonDialogCancel = me.newSecretaryCreationClose;
		newCont.onCustomerPersonDialogSave = me.newSecretaryCreationSave;
		newDlg.setTitle(PSAFS.i18n.text.partner.customerPersonDialog.title.SECRETARY + " - " + BC.i18n.text.common.btn.neu.LABEL);
	},

	newSecretaryCreationClose: function(){
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			parentDialogId = vm.get("parentDialogId");
		if(parentDialogId != null && Ext.getCmp(parentDialogId) !== undefined){
			Ext.getCmp(parentDialogId).setLoading(false);
		}
		dlg.hide();
	},

	newSecretaryCreationSave: function () {
		var dlg = this.getView(),
			formPanel = dlg.getForm(),
			validationWarnings = [];

		dlg.setLoading(true);
		if (this.getView().down('psafsDealerContactPersonDetailForm').getController().doAdditionalValidation(formPanel, null, validationWarnings) === false) {
			dlg.setLoading(false);
		}
	},

	onCustomerPersonDialogItemDelete: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			params = {
				customerPersonId: vm.get('customerPersonId'),
				deactivateOnly: vm.get('isCustomerPersonReferenced'),
				mandantContext: vm.get('mandantContext')
			};

		BC.Msg.confirm(BC.i18n.text.common.dlg.deleteItem.TITLE, BC.i18n.text.common.msg.deleteItem.TEXT, function (button) {
			if (button === 'yes') {

				dlg.setLoading();

				BC.utils.RequestUtils
					.ajax({
						url: 'customer/deleteCustomerPerson.json',
						params: BC.utils.RequestUtils.encodeRequestParams(params),
						context: {
							mandantContext: vm.get('mandantContext')
						}
					})
					.then(function (result) {

						var data = result.data;

						if (result.success) {

							if (!Ext.Object.isEmpty(data)) {
								BC.utils.MessageUtils.showMsgBox(data);
							}
							if (vm.get('parentMode') === BC.utils.BehaviorUtils.modes.edit) {
								dlg.parentView.lookupViewModel().getStore('contactPartnerListGridStore').remove(vm.get('selectedRecord'));
							} else {
								if (vm.getParent().getView().hasListener('datachanged')) {
									vm.getParent().getView().fireEvent('datachanged');
								}
							}
						}
						dlg.hide();

					}).always(dlg.setLoading.bind(dlg, false))
					.done();
			}
		});
	},

	onCustomerPersonDialogEdit: function () {
		var vm = this.getViewModel();

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);
		vm.notify();
	},

	onCustomerPersonDialogSave: function () {
		var dlg = this.getView(),
			vm = this.getViewModel(),
			formPanel = dlg.getForm(),
			validationWarnings = [];

		dlg.setLoading(true);

		if (vm.get('dialogMode') === BC.utils.BehaviorUtils.modes.create) {
			vm.set('isCreate', true);
		} else {
			vm.set('isCreate', false);
		}

		if (this.getView().down('psafsDealerContactPersonDetailForm').getController().doAdditionalValidation(formPanel, null, validationWarnings) === false) {
			dlg.setLoading(false);
		}
	},

	onCustomerPersonDialogCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			dlgMode = vm.get('dialogMode');

		if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
			me.onCustomerPersonDialogClose();
		} else {
			BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
				function (choice) {
					if (choice === 'yes') {
						me.onLoadDialog(vm.get('customerPersonId'), BC.utils.BehaviorUtils.modes.view);
					}
				}, {
					mandantContext: me.getViewModel().get('mandantContext')
				}
			);
		}
	},

	onCustomerPersonDialogClose: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			store = dlg.parentView.lookupViewModel().getStore('contactPartnerListGridStore'),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.customer.CustomerPersonDetailOTO}
			 */
			dialogRecord = vm.get('dialogRecord'),
			metaData = PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata,
			storeRecord = store.getModel().create();

		if (dlg.isManualRecordEntry) {
			if (vm.get('isCreate')) {

				storeRecord.set(metaData.contactPersonId.name, vm.get('customerPersonId'));
				storeRecord.set(metaData.contactParticipantType.name, PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CUSTOMER_PERSON.name);
				storeRecord.set(metaData.firstName.name, dialogRecord.firstName);
				storeRecord.set(metaData.lastName.name, dialogRecord.lastName);
				storeRecord.set(metaData.phone.name, dialogRecord.businessPhone);
				storeRecord.set(metaData.email.name, dialogRecord.email);
				storeRecord.set(metaData.participating.name, vm.get('parentMode') !== BC.utils.BehaviorUtils.modes.view);

				store.insert(0, storeRecord);
				vm.set('selectedRecord', storeRecord);
			} else {
				if (selectedRecord && vm.get('dialogMode') !== BC.utils.BehaviorUtils.modes.create) {
					selectedRecord.beginEdit();

					selectedRecord.set(metaData.email.name, dialogRecord.email);
					selectedRecord.set(metaData.firstName.name, dialogRecord.firstName);
					selectedRecord.set(metaData.lastName.name, dialogRecord.lastName);
					selectedRecord.set(metaData.phone.name, dialogRecord.businessPhone);

					selectedRecord.endEdit();
				}
			}
		}
		vm.set('isCreate', false);
		dlg.hide();
	}
});