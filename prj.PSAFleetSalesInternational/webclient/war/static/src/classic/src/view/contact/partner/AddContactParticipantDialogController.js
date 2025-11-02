/**
 * AddContactParticipantDialogController
 *
 * @author Sreeraj Rajappan
 * @since 07-02-2018
 */
Ext.define('PSAFS.view.contact.partner.AddContactParticipantDialogController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.psafsAddContactParticipantDialogController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactParticipantOTOModel',
		'PSAFS.modelGen.contact.ContactPersonDetailOTOModel'
	],

	onLoadDialog: function (contactId, mode) {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			modeLabel = mode === BC.utils.BehaviorUtils.modes.edit ? BC.i18n.text.common.btn.edit.LABEL :
				mode === BC.utils.BehaviorUtils.modes.create ? BC.i18n.text.common.btn.neu.LABEL : BC.i18n.text.common.btn.details.LABEL,
			url = mode === BC.utils.BehaviorUtils.modes.create ? 'contact/readContactPersonForTemplate.json' : 'contact/readContactPersonDetail.json',
			params = {};

		dlg.setTitle(PSAFS.i18n.text.common.title.OTHERCONTACTPERSON + " - " + modeLabel);
		dlg.show();
		dlg.setLoading(true);

		if (mode === BC.utils.BehaviorUtils.modes.create) {
			params.contactId = contactId;
			vm.set('contactId', contactId);
			vm.set('selectedRecord', null);
		}
		else {
			params.contactPersonId = contactId;
			vm.set('contactPersonId', contactId);
		}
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
				/**
				 * @type {PSAFS.contact.ContactPersonDetailOTO / PSAFS.contact.ContactPersonDetailOTO} data
				 */
				var data = result.data;
				if (result.success && data) {

					vm.set('participantDlgRecord', data);
					vm.set('selectedSalutation', data.salutation);
					vm.set(PSAFS.modelGen.contact.ContactPersonDetailOTOModel.metadata.contactPersonModificationPermissionLevel.name, data.contactPersonModificationPermissionLevel);
				}

				vm.set('participantDlgMode', mode);
				vm.notify();

			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onParticipantDlgEdit: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel();

		vm.set('participantDlgMode', BC.utils.BehaviorUtils.modes.edit);
		dlg.setTitle(PSAFS.i18n.text.common.title.OTHERCONTACTPERSON + " - " + BC.i18n.text.common.btn.edit.LABEL);
	},

	onParticipantDlgSave: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			dlgMode = vm.get('participantDlgMode'),
			params = me.createParticipantParams(),
			url = dlgMode === BC.utils.BehaviorUtils.modes.create ? 'contact/createContactPerson.json' : 'contact/updateContactPerson.json';

		dlg.setLoading();

		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {
				var data = result.data;
				if (result.success) {
					if (data) {
						if (dlgMode === BC.utils.BehaviorUtils.modes.create) {

							vm.set('contactPersonId', data.id);
							me.onLoadDialog(data.id, BC.utils.BehaviorUtils.modes.view);

							vm.set('isCreated', true);
						}
						else {
							me.onLoadDialog(data.id, BC.utils.BehaviorUtils.modes.view);
							vm.set('isCreated', false);
						}
						vm.set(PSAFS.modelGen.contact.ContactPersonDetailOTOModel.metadata.contactPersonModificationPermissionLevel.name, data.contactPersonModificationPermissionLevel);
					}
					else {
						me.onLoadDialog(vm.get('contactPersonId'), BC.utils.BehaviorUtils.modes.view);
					}
				}

				vm.notify();
			}).always(dlg.setLoading.bind(dlg, false))
			.done();

		dlg.setLoading(false);
	},

	createParticipantParams: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.contact.ContactParticipantOTO / PSAFS.contact.ContactPersonDetailOTO} participantDlgRecord
			 */
			participantDlgRecord = vm.get('participantDlgRecord'),
			dlgMode = vm.get('participantDlgMode'),
			/**
			 * @type {PSAFS.contact.ChangedContactPersonITO / PSAFS.contact.NewContactPersonITO}
			 */
			params = {},
			/**
			 * @type {PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			contactDetailData = vm.get('contactDetailData'),
			contactId = contactDetailData.contactId;

		if (dlgMode === BC.utils.BehaviorUtils.modes.create) {
			params.contactId = contactId;
		}
		else {
			params.changeTimestamp = participantDlgRecord.changeTimestamp;
			params.contactPersonId = participantDlgRecord.contactPersonId;
		}

		params.firstName = participantDlgRecord.firstName;
		params.lastName = participantDlgRecord.lastName;
		params.phone = participantDlgRecord.phone;
		params.email = participantDlgRecord.email;
		params.salutationId = Ext.isObject(vm.get('selectedSalutation')) ? vm.get('selectedSalutation').id : vm.get('selectedSalutation');
		params['mandantContext'] = vm.get('mandantContext');

		return params;
	},

	onParticipantDlgCancel: function () {
		var me = this,
			vm = me.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			dlgMode = vm.get('participantDlgMode');

		if(dlgMode === BC.utils.BehaviorUtils.modes.create){
			me.onParticipantDlgClose();
		}
		else{
			if (selectedRecord) {
				BC.Msg.confirm(BC.i18n.text.common.dlg.confirm.TITLE, BC.i18n.text.common.msg.confirmCancelAllChanges.TEXT,
					function (choice) {
						if (choice === 'yes') {
							selectedRecord.cancelEdit();
							me.onLoadDialog(vm.get('contactPersonId'), BC.utils.BehaviorUtils.modes.view);
						}
					}, {
						mandantContext: me.getViewModel().get('mandantContext')
					}
				);
			}
		}
	},

	onParticipantDlgClose: function () {
		var me = this,
			dlg = me.getView(),
			vm = me.getViewModel(),
			store = dlg.parentView.lookupViewModel().getStore('contactPartnerListGridStore'),
			selectedRecord = vm.get('selectedRecord'),
			record = store.getModel().create(),
			metaData = PSAFS.modelGen.contact.ContactParticipantOTOModel.metadata,
			/**
			 * @type {PSAFS.contact.ContactParticipantOTO}
			 */
			participantDlgRecord = vm.get('participantDlgRecord');

		if (vm.get('isCreated')) {

			record.set(metaData.participating.name, true);
			record.set(metaData.contactPersonId.name, vm.get('contactPersonId'));

			if (Ext.isEmpty(participantDlgRecord.contactParticipantType)) {
				participantDlgRecord.contactParticipantType = PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CONTACT_PERSON.name;
			}

			record.set(metaData.contactParticipantType.name, participantDlgRecord.contactParticipantType);
			record.set(metaData.email.name, participantDlgRecord.email);
			record.set(metaData.firstName.name, participantDlgRecord.firstName);
			record.set(metaData.lastName.name, participantDlgRecord.lastName);
			record.set(metaData.phone.name, participantDlgRecord.phone);

			store.insert(0, record);
		}
		else {

			if (selectedRecord) {
				selectedRecord.set(metaData.email.name, participantDlgRecord.email);
				selectedRecord.set(metaData.firstName.name, participantDlgRecord.firstName);
				selectedRecord.set(metaData.lastName.name, participantDlgRecord.lastName);
				selectedRecord.set(metaData.phone.name, participantDlgRecord.phone);

				selectedRecord.endEdit();
			}
		}

		dlg.parentView.down('bcGridPanel').getView().refresh();

		vm.set('isCreated', false);
		dlg.hide();
	}
});