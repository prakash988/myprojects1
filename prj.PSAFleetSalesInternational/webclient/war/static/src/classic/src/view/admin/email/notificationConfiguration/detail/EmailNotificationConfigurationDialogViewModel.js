/**
 * Email Notification Configuration Dialog View Model
 *
 * @author ilja.meleskevic
 * @since 20.06.2023
 */
Ext.define('PSAFS.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialogViewModel', {
	extend: 'Ext.app.ViewModel',
	alias: 'viewmodel.psafsEmailNotificationConfigurationDialogViewModel',

	requires: [
		'BC.model.KeyValueModel',
		'BC.store.KeyValueStore',
		'BC.utils.BehaviorUtils',
		'PSAFS.i18n'
	],

	uses: [
		'BC.utils.RecordUtils'
	],

	stores: {
		marketStore: {
			type: 'bcKeyValueStore',
			url: 'admin/email/emailNotificationConfiguration/readAvailableMarketList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
		},

		userStore: {
			type: 'bcKeyValueStore',
			url: 'admin/email/emailNotificationConfiguration/readAvailableUserList.json',
			tContext: '{tContext}',
			model: 'BC.model.KeyValueModel',
			remoteFilter: true,
			addEmptyValue: true,
			proxy: {
				extraParams: {
					marketId: '{emailNotificationConfigurationDetail.market.id}'
				}
			}
		},
	},

	formulas: {
		dialogTitle: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === BC.utils.BehaviorUtils.modes.view
					? PSAFS.i18n.text.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialogViewModel.TITLE
					: PSAFS.i18n.text.view.admin.email.notificationConfiguration.detail.EmailNotificationConfigurationDialogViewModel.TITLE + ' - ' + BC.utils.BehaviorUtils.getModeLabel(dialogMode);
			}
		},

		userFieldDisabled: {
			bind: {
				dialogMode: '{dialogMode}',
				selectedMarket: '{selectedMarket}'
			},
			get: function (data) {
				if (data.dialogMode === 'view') {
					return true;
				} else if ( data.dialogMode === 'create' && !data.selectedMarket) {
					return true;
				}
			}
		},

		emailTextFieldDisabled: {
			bind: {
				dialogMode: '{dialogMode}',
				user: '{emailNotificationConfigurationDetail.user}'
			},
			get: function (data) {
				if (data.dialogMode === 'view'  ) {
					return true;
				} else {
					return !!BC.utils.RecordUtils.idOf(data.user);
				}

			}
		},

		checkboxesDisabled: {
			bind: '{dialogMode}',
			get: function (dialogMode) {
				return dialogMode === 'view';
			}
		},

		isEventGroupCheckboxChecked: {
			bind: {
				emailNotificationConfigurationDetail: '{emailNotificationConfigurationDetail}'
			},
			get: function (data) {
				const selectedItems = [];

				if (data.emailNotificationConfigurationDetail) {
					const eventItemList = data.emailNotificationConfigurationDetail.emailNotificationEventGroupList[0].emailNotificationEventItemList
					;

					eventItemList.forEach((eventItem) => {
						if (eventItem.selected) {
							selectedItems.push(eventItem);
						}
					});
				}
				return selectedItems.length > 0;
			}
		}

	},

	data: {
		dialogMode: null,
		emailNotificationConfigurationId: null,                             //it is required when the dialogMode is "view" or "edit"
		//private ------------------------------------------------------------------------------------
		emailNotificationConfigurationDetail: null,
		selectedUser: null,
		selectedMarket: null,
	}
});