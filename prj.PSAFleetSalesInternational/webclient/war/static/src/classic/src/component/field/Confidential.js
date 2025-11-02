/**
 * Confidential field to indicate whether respective information is confidential
 *
 * @author ilja.meleskevic
 * @since 11/01/2024
 */
Ext.define('PSAFS.component.field.Confidential', {
	extend: 'Ext.Container',
	alias: 'widget.psafsConfidentialField',

	requires: [
		'PSAFS.i18n'
	],
	hidden: true,
	items: [
		{
			xtype: 'box',
			padding: '10 0 10 0',
			html: '<span style="background: red; color: white; font-size: 14px; font-weight: bold; padding: 5px 20px;">' +
				PSAFS.i18n.text.component.field.Confidential.TEXT +
				'</span>',
		}
	]
});