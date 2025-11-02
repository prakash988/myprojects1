/**
 * Base Condition Template Upload Dialog
 *
 * @author Vivek.gn
 * @since 23-10-2020
 */
Ext.define('PSAFS.view.protocol.condition.massOperation.problem.ProtocolMassOperationProblemDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsProtocolMassOperationProblemDialog',

	requires: [
		'BC.component.Button',
		'Ext.toolbar.Fill',
		'PSAFS.i18n'
	],

	/** @type {String}  ensure url is available before protocolDescriptorId */
	url: null,

	config: {
		/**
		 * @cfg {String} protocolDescriptorId
		 * The identifier for either the protocol modification descriptor or the protocol creation descriptor.
		 * This can be one of the following:
		 * - `PSAFS.protocol.massoperation.ProtocolModificationDescriptorItemOTO.metadata.protocolModificationDescriptorId.name`
		 * - `PSAFS.protocol.massoperation.ProtocolCreationDescriptorItemOTO.metadata.protocolOperationDescriptorId.name`
		 */
		protocolDescriptorId: null
	},

	scrollable: true,
	autoWidth: true,
	autoHeight: true,
	minWidth: 400,
	maxWidth: 1730,
	minHeight: 150,
	maxHeight: 590,

	useDefaultPadding: true,

	constrain: true,
	modal: true,
	bodyPadding: 8,

	closable: false,

	modeHolder: true,

	title: PSAFS.i18n.text.view.protocol.condition.massOperation.problem.ProtocolMassOperationProblemDialog.TITLE,

	updateProtocolDescriptorId: function () {
		const me = this,
			params = {
				protocolDescriptorId: this.getProtocolDescriptorId()
			};

		this.setLoading(true);
		this.removeAll();

		BC.utils.RequestUtils
			.ajax({
				url: this.url,
				params: BC.utils.RequestUtils.encodeRequestParams(params)
			})
			.then(function (result) {
					if (result.success) {
						/** @type {BC.MessageOTO[]} */
						const data = result.data;
						for (let i = 0; i < data.length; i++) {
							me.add({
								xtype: 'component',
								margin: '0 0 4 0',
								html: '<div style="width:100px;display: table-cell;">' + data[i].messageType.text + '</div><div style="display: table-cell;">' + data[i].text + '</div></br>'
							});
						}
					}
					me.setLoading(false);
				}
			)
			.done();
	},

	bbar: [
		'->',
		BC.component.Button.createButtonClose({
			handler: function (button) {
				const dialog = button.up('bcDialogWindow');
				//dialog.removeAll();
				dialog.hide();
			}
		})
	],


});