/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 22.11.2018
 */
Ext.define('SDSC.view.test.testWidgets.TmpTestFilterResultBWidget', {
    extend: 'Ext.Container',
	alias: 'widget.sdscTmpTestFilterResultBWidget',

	requires: [
		'BC.field.TextField'
	],

	margin: 10,

	cls: 'sdsc-Tmp-TestFilterResultBWidget',

	items: [
		{
			html: 'sdscTmpTestFilterResultBWidget'
		},
		{
			xtype: 'bcTextField',
			label: 'result B'
		}
	]
});