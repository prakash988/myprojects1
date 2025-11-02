/**
 * Protocol Opportunity Dialog
 * - shared dialog - used on 5 places, more in JIRA
 *
 * @see PSAFSI-2067 C1st: New workflow - opportunity selection (PL)
 *
 * @author petr.darbujan
 * @since 20.09.2022
 */
Ext.define('PSAFS.view.protocol.ProtocolOpportunityDialog', {
	extend: 'BC.component.FormDialogWindow',
	alias: 'widget.psafsProtocolOpportunityDialog',

	requires: [
		'BC.component.form.KeyValueCombo',
		'BC.i18n',
		'BC.store.KeyValueStore',
		'Ext.data.proxy.Memory',
		'Ext.layout.container.VBox',
		'PSAFS.component.Button',
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.view.protocol.ProtocolOpportunityDialog.TITLE,

	config: {

		/**
		 * @cfg {PSAFS.protocol.opportunity.OpportunityDataOTO}  opportunityData
		 */
		opportunityData: null,

		callback: null
	},

	listeners: {
		render: function () {
			if (this.opportunityData) {
				this.manageOpportunityData(this.opportunityData);
			}
		}
	},


	modal: true,
	width: 500,

	form: {
		margin: 0,
		padding: 0,
		markEditableFields: true,
		buttons: [

			PSAFS.component.Button.createButtonSave({
				text: BC.i18n.text.common.item.trueText.TEXT,
				handler: function () {
					const dialog = this.up('bcFormDialogWindow');
					if (Ext.isFunction(dialog.callback)) {
						dialog.callback(this.up('bcFormDialogWindow').down('bcComboBox').getValue());
					}
					dialog.hide();
				}
			}),
			PSAFS.component.Button.createButtonCancel({
				text: BC.i18n.text.common.item.falseText.TEXT,
				handler: function () {
					const dialog = this.up('bcFormDialogWindow');
					if (Ext.isFunction(dialog.callback)) {
						dialog.callback(null);
					}
					dialog.hide();
				}

			})
		],
		layout: {
			type: 'vbox',
			align: 'stretch'
		},
		items: [
			{
				xtype: 'box',
				html: PSAFS.i18n.text.view.protocol.ProtocolOpportunityDialog.QUESTION,
				style: 'font-weight: bold'
			},
			{
				xtype: 'bcKeyValueCombo',
				fieldLabel: PSAFS.i18n.text.view.protocol.ProtocolOpportunityDialog.field.OPPORTUNITYID,
				name: 'opportunityId',
				forceSelection: true,
				queryMode: 'local',
				store: {
					type: 'bcKeyValueStore',
					proxy: {
						type: 'memory'
					}
				}
			}
		]
	},

	/**
	 * @param {PSAFS.protocol.opportunity.OpportunityDataOTO}  opportunityData
	 */
	updateOpportunityData: function (opportunityData) {
		if (this.rendered) {
			this.manageOpportunityData(opportunityData);
		}
	},

	/**
	 * @param {PSAFS.protocol.opportunity.OpportunityDataOTO}  opportunityData
	 */
	manageOpportunityData: function (opportunityData) {
		const opportunityField = this.down('bcComboBox');
		opportunityField.getStore().loadRawData(opportunityData.availableOpportunityList);
		opportunityField.setValue(opportunityData.defaultOpportunity);

	}

});