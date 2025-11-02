/**
 * GMap Dialog
 *
 * @author Sreeraj Rajappan
 * @since 07-12-2017
 */
Ext.define('PSAFS.view.dealer.GMapDialog', {
	extend: 'BC.component.DialogWindow',
	alias: 'widget.psafsGMapDialog',

	requires: [
		'Ext.container.Container',
		'Ext.layout.container.Fit',
		'PSAFS.view.dealer.DealerDetailTabController',
		'PSAFS.view.dealer.DealerDetailTabViewModel'
	],

	controller: /*  */ 'psafsDealerDetailTabController',
	viewModel: { type: 'psafsDealerDetailTabViewModel' },

	closable: true,
	closeAction: 'hide',
	width: 650,
	height: 450,
	constrain: true,
	modal: true,

	bind: {
		title: '{gMapTitle}'
	},

    items: [
		{
			xtype: 'container',
			layout: 'fit',
			referenceHolder: true,
			reference: 'mapHolder'
		}
    ]
});