/**
 * DealerContactBrowseSubTabController
 *
 * @author Sreeraj Rajappan
 * @since 18-12-2017
 */
Ext.define('PSAFS.view.dealer.contact.DealerContactBrowseSubTabController', {
	extend: 'BC.view.panel.TabController',
    alias: 'controller.psafsDealerContactBrowseSubTabController',

	requires: [
		'BC.i18n',
		'BC.utils.BehaviorUtils',
		'BC.utils.RequestUtils',
		'PSAFS.EnumMetadata',
		'PSAFS.i18n',
		'PSAFS.modelGen.contact.ContactBrowseViewOTOModel',
		'PSAFS.modelGen.contact.NewContactForModificationOTOModel'
	],

	onRefresh: function () {
		var store = this.getViewModel().getStore('gridStore');

		if(store){
			this.getViewModel().getStore('gridStore').reload();
		}
	},

	/**
	 * @param {BC.data.GridStore} store
	 * @param {Object} data  {
	 */
	onGridStoreResponseData: function (store, data) {
		var vm = this.getViewModel(),
			/** @type {PSAFS.contact.ContactBrowseViewOTO} */
			d = data.data;

		vm.set(
			PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactCreationPermissionLevel.name,
			d.contactCreationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactsModificationPermissionLevel.name,
			d.contactsModificationPermissionLevel
		);
		vm.set(
			PSAFS.modelGen.contact.ContactBrowseViewOTOModel.metadata.contactListExportPermissionLevel.name,
			d.contactListExportPermissionLevel
		);
	},

	onEdit: function () {
		var vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.contact.ContactItemOTO} data
			 */
			data = Ext.isEmpty(selectedRecord) ? selectedRecord : selectedRecord.getData(),
			contactId = Ext.isObject(data) ? data.contactId : null;

		this.onOpenContactDetailTab(BC.utils.BehaviorUtils.modes.edit, contactId);
	},

	onCreatePlannedContact: function () {
		var me = this,
			contactState = PSAFS.EnumMetadata.contact.ContactState.constants.PLANNED.name;

		me.onLoadCreateContact(contactState);
	},

	onCreateClosedContact: function () {
		var me = this,
			contactState = PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name;

		me.onLoadCreateContact(contactState);
	},

	onLoadCreateContact: function (contactState) {
		var me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dlg = v.getNewContactDialog(),
			dlgVm = dlg.lookupViewModel(),
			contactEndTimeField = dlg.lookupReference('contactEndTimeField'),
			contactStartTimeField = dlg.lookupReference('contactStartTimeField'),
			contactTypeContainer = dlg.lookupReference('contactTypeContainer'),
			contactTypeItems = contactTypeContainer.items.items,
			params = {};

		dlg.setTitle(PSAFS.i18n.text.contact.dialog.title.CONTACTCREATION + " - " + BC.i18n.text.common.btn.neu.LABEL);
		dlg.setLoading(true);
		dlg.getForm().reset();
		dlg.parentView = v;
		dlg.show();

		params.dealerId = vm.get('dealerId');
		params.contactState = contactState;
		params.mandantContext = vm.get('mandantContext');

		BC.utils.RequestUtils
			.ajax({
				url: 'contact/readContactForModification.json',
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				context: {
					mandantContext: vm.get('mandantContext')
				}
			})
			.then(function (result) {

				/**
				 * @type{PSAFS.contact.NewContactForModificationOTO}
				 */
				var data = result.data;

				if (result.success && data) {

					var contactStateModificationPermissionName = PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactStateModificationPermissionLevel.name,
						contactTargetModificationPermissionName = PSAFS.modelGen.contact.NewContactForModificationOTOModel.metadata.contactTargetModificationPermissionLevel.name;

					vm.set('dialogRecord', data);
					vm.set('dialogMode', BC.utils.BehaviorUtils.modes.create);
					vm.set(contactStateModificationPermissionName, data.contactStateModificationPermissionLevel);
					vm.set(contactTargetModificationPermissionName, data.contactTargetModificationPermissionLevel);

					dlgVm.set('isContactTargetTypeDisabled', true);
					dlgVm.set('isCustomerComboDisabled', true);
					dlgVm.set('isContactStateDisabled', true);
					contactEndTimeField.setValue(null);
					contactEndTimeField.setRawValue(null);

					var contactStateId = Ext.isObject(data.contactState) ? data.contactState.id : null;
					contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ?
						contactEndTimeField.allowBlank = false : contactEndTimeField.allowBlank = true;

					contactEndTimeField.setMinValue(contactStartTimeField.getValue());

					dlg.getForm().validate();

					for (var i = 1; i < contactTypeItems.length; i++) {

						var btnId = Ext.isObject(contactTypeItems[i].contactType) ? contactTypeItems[i].contactType.name : null,
							contactTypeId = Ext.isObject(data.contactType) ? data.contactType.id : data.contactType;

						if (btnId === contactTypeId) {
							contactTypeItems[i].toggle(true);
						}
					}
					// Synchronously evaluate the permission formulae before mode binding
					vm.notify();
				}
			}).always(dlg.setLoading.bind(dlg, false))
			.done();
	},

	onBtnDetail: function () {
		var vm = this.getViewModel(),
			selectedRecord = vm.get('selectedRecord'),
			/**
			 * @type {PSAFS.contact.ContactItemOTO} data
			 */
			data = Ext.isEmpty(selectedRecord) ? selectedRecord : selectedRecord.getData(),
			contactId = Ext.isObject(data) ? data.contactId : null;

		this.onOpenContactDetailTab(BC.utils.BehaviorUtils.modes.view, contactId);
	},

	onOpenContactDetailTab: function (mode, contactId) {
		var v = this.getView(),
			vm = this.getViewModel();

		if (contactId) {
			PSAFS.MainTabPanel.openTab(Ext.apply({
					viewModel: {
						data: {
							dataId: contactId,
							contactDetailTabMode: mode,
							mandantContext: vm.get('mandantContext')
						}
					}
				},
				v.getContactDetailTabConfig())
			);
		}
	},

	lockUnlockRenderer: function (val) {
		var booleanCombo = this.getView().lookupReference('grid-icon-boolean-combo-filter');
		return val ? '<div style="width: 100%; text-align: center" data-qtip="' + booleanCombo.getTrueText() + '"><i class="fa fa-lock"></i></div>' :
			'<div style="width: 100%; text-align: center" data-qtip="' + booleanCombo.getFalseText() + '"><i class="fa fa-unlock"></i></div>';
	}
});