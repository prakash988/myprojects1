/**
 * TODO - add description
 *
 * @author User
 * @since 23-07-2019
 */
Ext.define('SDSC.testMain.TestModernMain', {
	extend: 'Ext.tab.Panel',
	alias: 'widget.sdscTestModernMain',
	xtype: 'sdscTestMain',
	requires: [
		// 'BCCT.testButtons.AllBcButtonsTestPage',
		// 'BCCT.testButtons.ButtonTestPage',
		// 'BCCT.testCKEditor.CKEditorTestPage',
		// 'BCCT.testCropBox.CropBoxTestPage',
		// 'BCCT.testGalleries.GalleriesTestPage',
		// 'BCCT.testGrids.GridsTestPage',
		// 'BCCT.testInputFields.InputFieldsTestPage',
		// 'BCCT.testStandardComponents.standardComponentsTestPage',
		// 'BCCT.testTiles.TilesTestPage',
		// 'BCCT.testUploadField.UploadFieldTestPage',
		'Ext.plugin.Responsive',
		'SDSC.testMain.TestModernMainController',
		'SDSC.testMain.TestModernMainViewModel'
	],

	ui: 'navigation',

	tabBarHeaderPosition: 1,
	titleRotation: 0,
	tabRotation: 0,

	header: {
		layout: {
			align: 'stretchmax'
		},
		title: {
			test: 'Test Theme Page',
			flex: 0
		},
		iconCls: 'fa-th-list'
	},

	tabBar: {
		flex: 1,
		layout: {
			align: 'stretch',
			overflowHandler: 'none'
		}
	},

	responsiveConfig: {
		tall: {
			headerPosition: 'top'
		},
		wide: {
			headerPosition: 'left'
		}
	},

	defaults: {
		bodyPadding: 20,
		tabConfig: {
			plugins: 'responsive',
			responsiveConfig: {
				wide: {
					iconAlign: 'left',
					textAlign: 'left'
				},
				tall: {
					iconAlign: 'top',
					textAlign: 'center',
					width: 120
				}
			}
		}
	},

	controller: 'testMain',
	viewModel: 'testMain',
	items: [
	// 	{
	// 	title: 'BC Buttons',
	// 	iconCls: 'x-fa fa-cog',
	// 	items: [{ xtype: 'bcctAllBcButtonTestPage' }]
	// }, {
	// 	title: 'Mode Behaivor',
	// 	iconCls: 'x-fa fa-cog',
	// 	items: [{ xtype: 'bcctInputFields' }]
	// }, {
	// 	title: 'Project Specific Buttons',
	// 	iconCls: 'x-fa fa-cog',
	// 	items: [{ xtype: 'bcctButtonTestPage' }]
	// }/*, {
	// 	title: 'Icon Mapper',
	// 	iconCls: 'x-fa fa-flag',
	// 	items:[{xtype: 'sdscIconMapperTest'}]
	// }*/, {
	// 	title: 'CK Editor',
	// 	iconCls: 'x-fa fa-pencil-square-o',
	// 	items: [{ xtype: 'bcctCkEditorTest' }]
	// }, {
	// 	title: 'Standard components',
	// 	iconCls: 'x-fa fa-cog',
	// 	items: [{ xtype: 'bcctStandardComponents' }]
	// }, {
	// 	title: 'Tiles',
	// 	iconCls: 'x-fa fa-cog',
	// 	items: [{ xtype: 'bcctTiles' }]
	// }, {
	// 	title: 'Grids, lists ' +
	// 		'</br> & infite loading',
	// 	iconCls: 'x-fa fa-th',
	// 	items: [{ xtype: 'bcctGrids' }]
	// }, {
	// 	title: 'Galleries',
	// 	iconCls: 'x-fa fa-cog',
	// 	items: [{ xtype: 'bcctGalleries' }]
	// }, {
	// 	title: 'Crop Box',
	// 	iconCls: 'x-fa fa-crop',
	// 	items: [{ xtype: 'bcctCropBoxTest' }]
	// }/*, {
	// 	title: 'Comboboxes Mixin',
	// 	iconCls: 'x-fa fa-crop',
	// 	items:[{xtype: 'sdscComboboxes'}]
	// }*/, {
	// 	title: 'Upload Field',
	// 	iconCls: 'x-fa fa-upload',
	// 	items: [{ xtype: 'bcctUploadField' }]
	// }
	]
});
