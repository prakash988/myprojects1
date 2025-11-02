/**
 * MailingListWidgetController
 *
 * @author ilja.meleskevic
 * @since 19/03/2024
 */
Ext.define('SDSC.community.widgets.mailingList.MailingListWidgetController', {
	extend: 'Ext.app.ViewController',
	alias: 'controller.sdscMailingListWidgetController',

	requires: [
		'BC.utils.MessageUtils',
		'BC.utils.RequestUtils',
	],

	onRefresh: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			mailingListId = v.getWidgetContextData().mailingListId;

		vm.set('mailingListId', mailingListId);
		vm.set('modifiedEmail', null);

		const store = me.getStore('mailingListStore');
		if (store) {
			store.reload();
		}
	},

	onMailingListResponseData: function (store, result) {
		const vm = this.getViewModel();

		if (result.success && result.data) {
			vm.set('mailingListItemCreationPermissionLevel', result.data.mailingListItemCreationPermissionLevel);
		}
	},

	onEmailAddressSave: function () {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			emailField = v.down('bcTextField'),
			email = emailField.getValue(),
			mailingListId = vm.get('mailingListId'),
			modifiedEmail = vm.get('modifiedEmail'),
			emailRegex = /^[^\s@]+@[^\s@]+\.[^\s@]+$/;

		if (!emailField.validate() || !emailRegex.test(email)) {
			return;
		}

		const url = modifiedEmail
			? 'admin/modifyMailingListItem.json'
			: 'admin/createMailingListItem.json';

		const params = modifiedEmail
			? BC.utils.RequestUtils.encodeRequestParams({
				mailingListItemId: modifiedEmail.mailingListItemId,
				email: email,
				changeTimestamp: modifiedEmail.changeTimestamp
			})
			: BC.utils.RequestUtils.encodeRequestParams({
				mailingListId: mailingListId,
				email: email
			});

		me.doSave(url, params);
	},


	/**
	 * @param {string} url The URL for the AJAX request.
	 * @param {Object} params The encoded (minimized) data to be sent.
	 */
	doSave: function (url, params) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dialog = v.getEmailAddressDialog();

		v.mask();
		BC.utils.RequestUtils
			.ajax({
				url: url,
				params: params,
				tContext: vm.get('tContext')
			})
			.then(function (result) {
				if (result.success === true) {
					dialog.destroy();
				}
				me.onRefresh();
			})
			.always(function () {
				v.unmask();
			})
			.done();
	},


	onMailingListItemDelete: function (cmp, e) {
		const me = this,
			vm = me.getViewModel(),
			v = me.getView(),
			record = e.record,
			changeTimestamp = record.data.changeTimestamp;

		BC.utils.MessageUtils.showDeleteConfirmation(function (choice) {
			if (choice === 'yes') {
				v.mask();
				BC.utils.RequestUtils
					.ajax({
						url: 'admin/deleteMailingListItem.json',
						params: {
							mailingListItemId: record.getId(),
							changeTimestamp: changeTimestamp
						},
						tContext: vm.get('tContext')
					})
					.then(function (result) {
						if (result.success === true) {
							me.onRefresh();
						}
					})
					.always(function () {
						v.unmask();
					})
					.done();
			}
		});
	},

	onMailingListItemEdit: function (cmp, e) {
		const me = this,
			v = me.getView(),
			vm = me.getViewModel(),
			dialog = v.getEmailAddressDialog(),
			record = e.record;

		vm.set('modifiedEmail', record.data);
		v.down('bcTextField').setValue(record.data.email);
		dialog.show();

	},

	onMailingListItemCreate: function () {
		const dialog = this.getView().getEmailAddressDialog();
		dialog.show();
	},

	/**
	 * @param {Ext.Dialog} dialog
	 */
	onEmailDialogShow: function (dialog) {
		const formPanel = dialog.down('formpanel');
		formPanel.validate();
		formPanel.down('bcTextField').focus();
	}
});