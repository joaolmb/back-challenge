// src/main/java/br/com/fiap/dao/CampaignDao.java
package br.com.fiap.dao;

import br.com.fiap.model.Campaign;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CampaignDao {

    private static List<Campaign> campaigns = new ArrayList<>();
    private static long sequence = 0;

    public Campaign save(Campaign campaign) {
        campaign.setId(++sequence);
        campaigns.add(campaign);
        return campaign;
    }

    public List<Campaign> findAll() {
        return new ArrayList<>(campaigns);
    }

    public Campaign findById(Long id) {
        Optional<Campaign> optional = campaigns.stream().filter(c -> c.getId().equals(id)).findFirst();
        return optional.orElse(null);
    }

    public Campaign update(Long id, Campaign updatedCampaign) {
        Campaign campaign = findById(id);
        if (campaign != null) {
            campaign.setName(updatedCampaign.getName());
            campaign.setDescription(updatedCampaign.getDescription());
            campaign.setStartDate(updatedCampaign.getStartDate());
            campaign.setEndDate(updatedCampaign.getEndDate());
            return campaign;
        }
        return null;
    }

    public boolean delete(Long id) {
        Campaign campaign = findById(id);
        if (campaign != null) {
            campaigns.remove(campaign);
            return true;
        }
        return false;
    }
}