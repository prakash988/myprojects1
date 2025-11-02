/**
 * TODO - add description
 *
 * @author adam.dressler
 * @since 22.11.2018
 */
Ext.define('SDSC.view.test.testWidgets.TmpTestFilterFilterResultAWidget', {
    extend: 'Ext.Container',
	alias: 'widget.sdscTmpTestFilterFilterResultAWidget',

	requires: [
		'BC.field.TextField'
	],

	cls: 'sdsc-Tmp-TmpTestFilterFilterResultAWidget',

	margin: 10,

	items: [
		{
			html: 'sdscTmpTestFilterFilterResultAWidget'
		},
		{
			xtype: 'bcTextField',
			label: 'result A'
		}
	]
});