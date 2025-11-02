/**
 * Extended model.
 *
 * @author jan.milota
 * @since 26.10.2016
 */
Ext.define('SDSC.model.community.forum.ForumCategoryViewModel', {
	extend: 'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel',

	requires: [
		'BC.data.AjaxProxy',
		'BC.data.JsonWriter',
		'SDSC.model.community.forum.ForumInfoModel',
		'SDSC.modelGen.community.forum.ForumCategoryViewOTOModel'
	],

	idProperty: SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forumCategoryId.name,

	hasOne: {
		name: SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.forum.name,
		model: 'SDSC.model.community.forum.ForumInfoModel'
	},

	proxy: {
		type: 'bcAjaxProxy',
		writer: {
			type: 'bcJsonWriter',
			dataExtractors: {
				destroy: function (record) {
					return {
						forumCategoryId: record.getId(),
						changeTimestamp: record.get(SDSC.modelGen.community.forum.ForumCategoryViewOTOModel.metadata.changeTimestamp.name)
					};
				}
			}
		},
		api: {
			destroy: 'forum/deleteCategory.json'
		}
	}
});