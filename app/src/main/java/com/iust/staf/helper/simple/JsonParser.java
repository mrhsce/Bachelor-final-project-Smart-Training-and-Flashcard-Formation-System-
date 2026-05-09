package com.iust.staf.helper.simple;


import com.iust.staf.helper.storage.AssetHelper;
import com.iust.staf.helper.storage.database.controler.DbManipulationHelper;
import com.iust.staf.helper.storage.database.controler.DbQueryHelper;
import com.iust.staf.helper.storage.database.models.field.Field;
import com.iust.staf.helper.storage.database.models.subfield.Subfield;
import com.iust.staf.helper.storage.database.models.word.Word;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class JsonParser {

    public static boolean createFieldAndSubfieldsFromJson(String text) {
        try {
            JSONObject mainObject = new JSONObject(text);
            JSONArray topics = mainObject.getJSONArray("topics");
            for (int i = 0; i < topics.length(); i++) {
                JSONObject topic = topics.getJSONObject(i);
                String name = topic.getString("name");
                String persianName = topic.getString("name-fa");
                JSONArray subtopics = topic.getJSONArray("subTopics");
                ArrayList<Subfield> subfields = new ArrayList<>();
                for (int j = 0; j < subtopics.length(); j++) {
                    JSONObject subtopic = subtopics.getJSONObject(j);
                    String subName = name + "--" + subtopic.getString("name");
                    String subPersianName = subtopic.getString("name-fa");
                    String link = subtopic.getString("link");
                    Subfield subfield = new Subfield(subName, subPersianName, link);
                    DbManipulationHelper.addSubfield(subfield);
                    subfields.add(subfield);
                    MessageHelper.Log("The subfield with name: " + subName + " has been added");
                }
                Field field = new Field(name, persianName, subfields);
                DbManipulationHelper.addField(field);
                MessageHelper.Log("The field with name: " + name + " has been added");
            }

        } catch (JSONException e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }


}
