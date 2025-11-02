/**
 * CustomerUserNotesTab
 *
 * @author Sreeraj Rajappan
 * @since 08-03-2018
 */
Ext.define('PSAFS.view.customerUser.note.CustomerUserNotesTab', {
	extend: 'BC.view.panel.Tab',
	alias: 'widget.psafsCustomerUserNotesTab',

	requires: [
		'PSAFS.i18n'
	],

	title: PSAFS.i18n.text.customerPortal.title.NOTE,

	items: [
		{
			xtype: 'box',
			margin: '20 10 20 22',
			maxWidth: 700,
			maxHeight: 500,
			autoScroll: true,
			cls: 'person-box-text',
			html: PSAFS.i18n.text.customerportal.text.NOTE
		}
	]
});