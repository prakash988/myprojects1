/**
 * NewContactDialogViewModel
 *
 * @author Sreeraj Rajappan
 * @since 16-10-2018
 */
Ext.define('PSAFS.view.common.contact.NewContactDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsNewContactDialogViewModel',

	requires: [
		'BC.store.KeyValueStore',
		'PSAFS.EnumMetadata'
	],

	stores: {
		contactDealersStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactDealers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		contactCustomersStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactCustomers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					mandantContext: '{mandantContext}'
				}
			}
		},

		contactCategoryStore: {
			type: 'bcKeyValueStore',
			url: 'contact/readContactCategoryList.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					contactTargetType: '{contactTargetType}',
					dealerId: '{dealerId}',
					customerId: '{customerId}'
				}
			}
		},

		responsibleUserStore: {
			type: 'bcKeyValueStore',
			url: 'contact/findResponsibleUsers.json',
			tContext: '{tContext}',
			proxy: {
				extraParams: {
					dealerId: '{dealerId}',
					customerId: '{customerId}'
				}
			}
		}
	},

	formulas: {
		contactStateId: {
			bind: '{dialogRecord}',
			/**
			 * @param {PSAFS.contact.NewContactForModificationOTO} dialogRecord
			 */
			get: function (dialogRecord) {
				var contactState = Ext.isObject(dialogRecord) ? dialogRecord.contactState : null;

				return Ext.isObject(contactState) ? contactState.id : contactState;
			}
		},

		maxDate: {
			bind: '{contactStateId}',
			get: function (contactStateId) {
				return contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ? new Date() : null;
			}
		},

		minDate: {
			bind: '{contactStateId}',
			get: function (contactStateId) {
				return contactStateId === PSAFS.EnumMetadata.contact.ContactState.constants.CLOSED.name ? null : new Date();
			}
		},

		minTime: {
			bind: '{startTime}',
			get: function (startTime) {
				return startTime ? Ext.Date.add(startTime, Ext.Date.MINUTE, 15) : null;
			}
		}
	},

	data: {
		startTime: null,
		endTime: null,
		dealerComboHidden: null,
		contactTargetType: null,
		selectedRecord: null,
		isDealerComboDisabled: null,
		isContactTargetTypeDisabled: null,
		isCustomerComboDisabled: null,
		isContactStateDisabled: null,
		responsibleUserDisabled: true,
		customerCategoryDisabled: true,
		dealerId: null,
		customerId: null
	}
});