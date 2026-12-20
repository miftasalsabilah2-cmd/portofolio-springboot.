
package com.portofolio.portofolio.service;

import com.portofolio.portofolio.model.Profile;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {

    public Profile getProfile() {
        return new Profile(
                "Mifta Salsabilah Lubis",
                "202515036",
                "Teknologi Rekayasa Perangkat Lunak",
                "profile.jpeg",
                "Saya adalah mahasiswa yang tertarik "
                        + "dengan teknologi dan pengembangan aplikasi web."
        );
    }
}
