/**
 * Customer Scoring Info fieldset
 *
 * @author ilja.meleskevic
 * @since 26/09/2023
 */
Ext.define('PSAFS.view.customer.profile.scoringInfo.CustomerScoringInfo', {
	extend: 'Ext.Container',
	alias: 'widget.psafsCustomerScoringInfo',

	requires: [
		'Ext.container.Container',
		'Ext.form.FieldSet',
		'Ext.layout.container.VBox',
		'PSAFS.i18n',
		'PSAFS.view.customer.profile.scoringInfo.CustomerScoringInfoController',
		'PSAFS.view.customer.profile.scoringInfo.CustomerScoringInfoViewModel'
	],

	viewModel: { type: 'psafsCustomerScoringInfoViewModel' },
	controller: /*  */ 'psafsCustomerScoringInfoController',

	listeners: {
		render: 'onRender',
	},

	layout: {
		type: 'vbox',
		align: 'stretch'
	},
	margin: '0 0 0 -60',

	items: [
		{
			xtype: 'fieldset',
			title: PSAFS.i18n.text.view.customer.profile.scoringInfo.CustomerScoringInfo.fieldset.TITLE,
			reference: 'customerScoringInfoFieldset',
			minHeight: 480,
			width: 480,
			layout: {
				type: 'vbox'
			}
		}

	]

});