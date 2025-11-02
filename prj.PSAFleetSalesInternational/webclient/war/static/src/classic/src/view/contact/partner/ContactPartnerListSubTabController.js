/**
 * ContactPartnerBrowseSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 07-02-2018
 */
Ext.define('PSAFS.view.contact.partner.ContactPartnerListSubTabController', {
	extend: 'BC.view.panel.TabController',
	alias: 'controller.psafsContactPartnerListSubTabController',

	requires: [
		'BC.utils.BehaviorUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.modelGen.contact.ContactDetailOTOModel'
	],

	onRefresh: function () {
		var me = this,
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.contact.ContactDetailOTO} contactDetailData
			 */
			contactDetailData = vm.get('contactDetailData'),
			contactParticipantList = contactDetailData.contactParticipantList,
			metaData = PSAFS.modelGen.contact.ContactDetailOTOModel.metadata;

		vm.getStore('contactPartnerListGridStore').loadRawData(contactParticipantList);
		vm.set(metaData.customerOrDealerPersonCreationPermissionLevel.name, contactDetailData.customerOrDealerPersonCreationPermissionLevel);
		vm.set(metaData.customerOrDealerPersonsModificationPermissionLevel.name, contactDetailData.customerOrDealerPersonsModificationPermissionLevel);
		vm.set(metaData.contactPersonCreationPermissionLevel.name, contactDetailData.contactPersonCreationPermissionLevel);
	},

	onEdit: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.contact.ContactParticipantOTO} selection
			 */
			selection = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').data : vm.get('selectedRecord');

		vm.set('dialogMode', BC.utils.BehaviorUtils.modes.edit);

		if (selection) {
			switch (selection.contactParticipantType) {
				case PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CUSTOMER_PERSON.name:
					me.loadContactPersonDialog(selection.contactPersonId, BC.utils.BehaviorUtils.modes.edit);
					break;

				case PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CONTACT_PERSON.name:
					me.loadDetail(selection.contactPersonId, BC.utils.BehaviorUtils.modes.edit);
					break;

				case PSAFS.EnumMetadata.contact.ContactParticipantType.constants.DEALER_PERSON.name:
					v.getDealerContactPersonDetailDialog().getController().loadDetail(selection.contactPersonId, BC.utils.BehaviorUtils.modes.edit);
					break;
			}
		}
	},

	onBtnDetail: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			/**
			 * @type {PSAFS.contact.ContactParticipantOTO} selection
			 */
			selection = Ext.isObject(vm.get('selectedRecord')) ? vm.get('selectedRecord').data : vm.get('selectedRecord');

		if (selection) {

			switch (selection.contactParticipantType) {

				case PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CUSTOMER_PERSON.name:
					me.loadContactPersonDialog(selection.contactPersonId, BC.utils.BehaviorUtils.modes.view, v.up('psafsContactDetailTab').mode);
					break;

				case PSAFS.EnumMetadata.contact.ContactParticipantType.constants.CONTACT_PERSON.name:
					me.loadDetail(selection.contactPersonId, BC.utils.BehaviorUtils.modes.view);
					break;

				case PSAFS.EnumMetadata.contact.ContactParticipantType.constants.DEALER_PERSON.name:
					v.getDealerContactPersonDetailDialog().getController().loadDetail(selection.contactPersonId, BC.utils.BehaviorUtils.modes.view);
					break;
			}

		}
	},

	loadContactPersonDialog: function (contactPersonId, mode, parentMode) {
		var v = this.getView(),
			vm = this.getViewModel(),
			dlg = v.getCustomerContactPersonDialog();

		vm.set('contactPersonId', contactPersonId);

		dlg.parentView = v;
		if(parentMode === BC.utils.BehaviorUtils.modes.edit) {
			dlg.isManualRecordEntry = true;
		} else {
			dlg.isManualRecordEntry = false;
		}
		dlg.getController().onLoadDialog(contactPersonId, mode, parentMode);
	},

	loadDetail: function (contactPersonId, mode) {
		var me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			dlg = v.getAddContactParticipantDialog();

		vm.set('dialogMode', mode);
		dlg.setMode(mode);
		vm.set('contactPersonId', contactPersonId);

		vm.notify();
		dlg.parentView = v;
		dlg.getController().onLoadDialog(contactPersonId, mode);
	},

	onCreateContactPerson: function () {
		var me = this,
		v = me.getView(),
		parentMode = v.up('psafsContactDetailTab').mode;

		me.loadContactPersonDialog(null, BC.utils.BehaviorUtils.modes.create, parentMode);
	},

	onCreateContactOtherPerson: function () {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			contactId = vm.get('dataId'),
			dlg = v.getAddContactParticipantDialog();

		dlg.parentView = v;
		dlg.getController().onLoadDialog(contactId, BC.utils.BehaviorUtils.modes.create);
	},

	onBeforeCheckChange: function () {
		var me = this,
			vm = me.getViewModel();

		if(vm.get('contactDetailTabMode') === BC.utils.BehaviorUtils.modes.view){
			return false;
		}
	}
});