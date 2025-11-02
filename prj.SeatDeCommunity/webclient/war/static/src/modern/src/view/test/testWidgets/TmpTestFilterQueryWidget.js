/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 22.11.2018
 */
Ext.define('SDSC.view.test.testWidgets.TmpTestFilterQueryWidget', {
	extend: 'Ext.Container',
	alias: 'widget.sdscTmpTestFilterQueryWidget',

	margin: 10,

	cls: 'sdsc-Tmp-TmpTestFilterQueryWidget',

	items: [
		{
			html: 'sdscTmpTestFilterQueryWidget'
		},
		{
			xtype: 'button',
			text: 'LoadConfig'
		}
	]
});