/**
 * Protocol Request Create Button
 *
 * @author petr.darbujan
 * @since 08.12.2022
 */
Ext.define('PSAFS.component.protocol.request.ProtocolRequestCreateButton', {
	extend: 'Ext.button.Button',
	alias: 'widget.psafsProtocolRequestCreateButton',

	requires: [
		'PSAFS.i18n'
	],

	uses: [
		'PSAFS.component.protocol.request.ProtocolRequestCreationDialog'
	],

	config: {
		/**
		 * @cfg {String| null} protocolId
		 */
		protocolId: null,
	},

	/**
	 * Fires the datachanged event on view where this button is placed
	 * @event datachanged
	 */


	/**
	 * Fires the newprotocolrequest event on view where this button is placed
	 * @event newprotocolrequest
	 */

	iconCls: 'bc-button-detailGrid-add-icon',
	highlight: true,
	text: PSAFS.i18n.text.protocol.detail.discountLines.button.text.CHANGE_REQUEST,
	protocolRequestCreationUrl: 'protocolRequest/createProtocolRequest.json',

	handler: function () {
		this.createProtocolRequest();
	},

	/**
	 * @param {Date} validSince
	 */
	createProtocolRequest(validSince = null) {
		const me = this,
			vm = this.lookupViewModel(),
			v = vm.getView(),
			params = { protocolId: this.getProtocolId(), validSince: validSince };

		v.setLoading(true);

		BC.utils.RequestUtils
			.ajax({
				url: me.protocolRequestCreationUrl /*'protocolRequest/createProtocolRequest.json'*/,
				params: BC.utils.RequestUtils.encodeRequestParams(params),
				tContext: vm.get('tContext'),
			})
			.then(function (result) {
				/** @type {PSAFS.protocol.request.ProtocolRequestCreationResultOTO} */
				const data = result.data;
				if (result.success && data) {
					if (data.validSinceNeeded) {
						const dialog = v.down('psafsProtocolRequestCreationDialog') || v.add({
							xtype: 'psafsProtocolRequestCreationDialog',
							owner: me
						});
						dialog.setProtocolRequestCreationResult(data);
						dialog.show();
					} else if (data.protocolRequestViewDescriptor) {
						const dialog = v.down('psafsProtocolRequestCreationDialog');
						if (dialog) {
							dialog.destroy();
						}
						if (v.hasListener('newprotocolrequest')) {
							v.fireEvent('newprotocolrequest', data.protocolRequestViewDescriptor);
						}
						if (v.hasListener('datachanged')) {
							v.fireEvent('refresh');  //refresh current view (where this button is located (to get new permission) except the ProtocolDetail view
						}
					}
				}
			}).always(v.setLoading.bind(v, false))
			.done();
	}

});
